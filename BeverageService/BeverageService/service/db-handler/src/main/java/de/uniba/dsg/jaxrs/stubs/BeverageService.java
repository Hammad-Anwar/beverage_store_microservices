package de.uniba.dsg.jaxrs.stubs;

import static com.mongodb.client.model.Filters.eq;
import static org.bson.codecs.configuration.CodecRegistries.fromProviders;
import static org.bson.codecs.configuration.CodecRegistries.fromRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Properties;
import java.util.concurrent.Semaphore;
import java.util.function.Consumer;

import org.bson.Document;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;

import com.mongodb.MongoClient;
import com.mongodb.MongoClientOptions;
import com.mongodb.MongoCredential;
import com.mongodb.ServerAddress;
import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.FindOneAndUpdateOptions;
import com.mongodb.client.model.ReturnDocument;
import com.mongodb.client.model.Updates;

import de.uniba.dsg.jaxrs.Configuration;
import de.uniba.dsg.jaxrs.model.Bottle;
import de.uniba.dsg.jaxrs.model.Crate;
import de.uniba.dsg.jaxrs.model.dto.BottleDTO;
import de.uniba.dsg.jaxrs.model.dto.CounterDTO;
import de.uniba.dsg.jaxrs.model.dto.CrateDTO;

public class BeverageService {

	private MongoCollection<BottleDTO> bottleCollection;
	private MongoCollection<CrateDTO> crateCollection;
	private MongoCollection<CounterDTO> counterCollection;

	private static final Semaphore sem = new Semaphore(1);
	private static BeverageService instance;

	private BeverageService() {
		final Properties props = Configuration.loadProperties();

		final MongoCredential credentials = MongoCredential.createCredential(props.getProperty("DB_USER"),
				props.getProperty("DB_USER_TABLE"), props.getProperty("DB_PWD").toCharArray());
		final MongoClientOptions options = MongoClientOptions.builder().sslEnabled(false).build();
		final MongoClient client = new MongoClient(new ServerAddress(props.getProperty("SERVICE_NAME"),
				Integer.parseInt(props.getProperty("MONGO_DB_PORT"))), credentials, options);

		final CodecRegistry pojoCodecRegistry = fromRegistries(MongoClient.getDefaultCodecRegistry(),
				fromProviders(PojoCodecProvider.builder().automatic(true).build()));

		final MongoDatabase database = client.getDatabase(props.getProperty("MONGO_DB_TABLE"))
				.withCodecRegistry(pojoCodecRegistry);
		bottleCollection = database.getCollection(props.getProperty("MONGO_DB_BOTTLE_COLLECTION"), BottleDTO.class);
		crateCollection = database.getCollection(props.getProperty("MONGO_DB_CRATE_COLLECTION"), CrateDTO.class);
		counterCollection = database.getCollection(props.getProperty("MONGO_DB_COUNTER_COLLECTION"), CounterDTO.class);

		Runtime.getRuntime().addShutdownHook(new Thread() {
			public void run() {
				client.close();
			}
		});
	}

	public static BeverageService getInstance() {
		try {
			sem.acquireUninterruptibly();
			if (BeverageService.instance == null) {
				BeverageService.instance = new BeverageService();
			}
		} finally {
			sem.release();
		}
		return BeverageService.instance;
	}

	private List<Bottle> convertBottle(FindIterable<BottleDTO> findIterable) {
		List<Bottle> bottles = new ArrayList<>();
		Consumer<BottleDTO> consumer = c -> bottles.add(c.convert());
		findIterable.forEach(consumer);
		return bottles;
	}

	public List<Bottle> getBottles() {
		List<Bottle> beverages = this.convertBottle(bottleCollection.find());

		if (beverages.size() == 0) {
			return null;
		}
		return beverages;
	}

	public Bottle getBottleById(int identifier) {
		List<Bottle> bottles = this.convertBottle(bottleCollection.find(eq("identifier", identifier)));

		if (bottles.size() == 0) {
			return null;
		}
		return bottles.get(0);
	}

	public boolean deleteBottle(int identifier) {
		long deleted = bottleCollection.deleteOne(eq("identifier", identifier)).getDeletedCount();
		if (deleted == 1) {
			return true;
		} else {
			return false;
		}
	}

	public Bottle addBottle(Bottle newBeverage) {
		BottleDTO newB = new BottleDTO(newBeverage);

		int nextIdentifier = getNextSequenceValue("bottlesId");
		newB.setIdentifier(nextIdentifier);

		bottleCollection.insertOne(newB);
		return this.getBottleById(newB.getIdentifier());
	}

	private int getNextSequenceValue(String sequenceName) {
		CounterDTO sequenceDocument = counterCollection.findOneAndUpdate(
				Filters.eq("_id", sequenceName),
				Updates.inc("seq", 1),
				new FindOneAndUpdateOptions().returnDocument(ReturnDocument.AFTER));
		return sequenceDocument.getSeq();
	}

	public Bottle updateBottle(int identifier, Bottle updateBottle) {

		Document document = new Document();

		Optional.ofNullable(updateBottle.getName()).ifPresent(d -> document.append("name", d));
		Optional.ofNullable(updateBottle.getInStock()).ifPresent(d -> document.append("inStock", d));
		Optional.ofNullable(updateBottle.getPrice()).ifPresent(d -> document.append("price", d));
		Optional.ofNullable(updateBottle.getSupplier()).ifPresent(d -> document.append("supplier", d));
		Optional.ofNullable(updateBottle.getVolume()).ifPresent(d -> document.append("volume", d));
		Optional.ofNullable(updateBottle.getVolumePercent()).ifPresent(d -> document.append("volumePercent", d));
		Optional.ofNullable(updateBottle.isAlcoholic()).ifPresent(d -> document.append("isAlcoholic", d));

		bottleCollection.updateOne(eq("identifier", identifier), new Document("$set", document));
		return this.getBottleById(identifier);
	}

	/////////////////////

	public List<Crate> getCrate() {
		return this.convertCrate(crateCollection.find());
	}

	private List<Crate> convertCrate(FindIterable<CrateDTO> findIterable) {
		List<Crate> crates = new ArrayList<>();

		Consumer<CrateDTO> consumer = c -> {
			Bottle bottle = this.getBottleById(c.getBottleIdentifier());
			crates.add(c.convert(bottle));
		};
		findIterable.forEach(consumer);
		return crates;
	}

	public List<Crate> getCrates() {
		List<Crate> beverages = this.convertCrate(crateCollection.find());

		if (beverages.size() == 0) {
			return null;
		}
		return beverages;
	}

	public Crate getCrateById(int identifier) {

		List<Crate> beverages = this.convertCrate(crateCollection.find(eq("identifier", identifier)));
		if (beverages.size() == 0) {
			return null;
		}
		return beverages.get(0);
	}

	public boolean deleteCrate(int identifier) {
		long deleted = crateCollection.deleteOne(eq("identifier", identifier)).getDeletedCount();
		if (deleted == 1) {
			return true;
		} else {
			return false;
		}
	}

	public Crate addCrate(Crate newCrate) {
		CrateDTO newC = new CrateDTO(newCrate);
		System.out.println(newCrate.getBottleId());
		newC.setBottleIdentifier(newCrate.getBottleId());
		int nextIdentifier = getNextSequenceValue("cratesId");
		newC.setIdentifier(nextIdentifier);

		crateCollection.insertOne(newC);

		return this.getCrateById(newC.getIdentifier());
	}

	public Crate updateCrate(int identifier, Crate updatedCrate) {

		Document document = new Document();

		Optional.ofNullable(updatedCrate.getNoOfBottles()).ifPresent(d -> document.append("noOfBottles", d));
		Optional.ofNullable(updatedCrate.getInStock()).ifPresent(d -> document.append("inStock", d));
		Optional.ofNullable(updatedCrate.getPrice()).ifPresent(d -> document.append("price", d));
		Optional.ofNullable(updatedCrate.getBottleId()).ifPresent(d -> document.append("bottleIdentifier", d));


		crateCollection.updateOne(eq("identifier", identifier), new Document("$set", document));
		return this.getCrateById(identifier);
	}
}
