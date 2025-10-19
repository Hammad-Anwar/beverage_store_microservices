// Connect to MongoDB and switch to the 'beverages' database
db.auth('admin', 'admin')
db = db.getSiblingDB('beverages')

// Create a user with appropriate privileges (if not already done)
db.createUser({
  user: 'tester',
  pwd: 'tester',
  roles: [
    {
      role: 'root',
      db: 'admin',
    },
  ],
});

db.createCollection("counters")

db.counters.insertMany([
  { _id: "bottlesId", seq: 0 },
  { _id: "cratesId", seq: 0 }
]);

db.bottles.createIndex({ identifier: 1 }, { unique: true });
db.crates.createIndex({ identifier: 1 }, { unique: true });

function getNextSequenceValue(sequenceName) {
    var sequenceDocument = db.counters.findOneAndUpdate(
        { _id: sequenceName },
        { $inc: { seq: 1 } },
        { returnDocument: "after" }
    );
    return sequenceDocument.seq;
}

db.bottles.insertMany([
  { identifier: getNextSequenceValue("bottlesId"), name: "Pils",                volume: 0.5, isAlcoholic: true,  volumePercent: 4.8,  price: 0.79, supplier: "Keesmann",       inStock: 34 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Helles",              volume: 0.5, isAlcoholic: true,  volumePercent: 4.9,  price: 0.89, supplier: "Mahr",            inStock: 17 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Boxbeutel",           volume: 0.75,isAlcoholic: true,  volumePercent: 12.5, price: 5.79, supplier: "Divino",          inStock: 11 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Tequila",             volume: 0.7, isAlcoholic: true,  volumePercent: 40.0, price:13.79, supplier: "Tequila Inc.",    inStock:  5 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Gin",                 volume: 0.5, isAlcoholic: true,  volumePercent: 42.0, price:11.79, supplier: "Hopfengarten",    inStock:  3 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Export Edel",         volume: 0.5, isAlcoholic: true,  volumePercent: 4.8,  price: 0.59, supplier: "Oettinger",       inStock: 66 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Premium Tafelwasser", volume: 0.7, isAlcoholic: false, volumePercent: 0.0,  price: 4.29, supplier: "Franken Brunnen", inStock: 12 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Wasser",              volume: 0.5, isAlcoholic: false, volumePercent: 0.0,  price: 0.29, supplier: "Franken Brunnen", inStock: 57 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Spezi",               volume: 0.7, isAlcoholic: false, volumePercent: 0.0,  price: 0.69, supplier: "Franken Brunnen", inStock: 42 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Grape Mix",           volume: 0.5, isAlcoholic: false, volumePercent: 0.0,  price: 0.59, supplier: "Franken Brunnen", inStock: 12 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Still",               volume: 1.0, isAlcoholic: false, volumePercent: 0.0,  price: 0.66, supplier: "Franken Brunnen", inStock: 34 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Cola",                volume: 1.5, isAlcoholic: false, volumePercent: 0.0,  price: 1.79, supplier: "CCC",             inStock: 69 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Cola Zero",           volume: 2.0, isAlcoholic: false, volumePercent: 0.0,  price: 2.19, supplier: "CCC",             inStock: 12 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Apple",               volume: 0.5, isAlcoholic: false, volumePercent: 0.0,  price: 1.99, supplier: "Juice Factory",   inStock: 25 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Orange",              volume: 0.5, isAlcoholic: false, volumePercent: 0.0,  price: 1.99, supplier: "Juice Factory",   inStock: 55 },
  { identifier: getNextSequenceValue("bottlesId"), name: "Lime",                volume: 0.5, isAlcoholic: false, volumePercent: 0.0,  price: 2.99, supplier: "Juice Factory",   inStock:  8 }
]);

db.crates.insertMany([
  { identifier: getNextSequenceValue("cratesId"), bottleIdentifier: 1,  noOfBottles: 20, price: 14.99, inStock: 3  },
  { identifier: getNextSequenceValue("cratesId"), bottleIdentifier: 2,  noOfBottles: 20, price: 15.99, inStock: 5  },
  { identifier: getNextSequenceValue("cratesId"), bottleIdentifier: 3,  noOfBottles: 6,  price: 30.00, inStock: 7  },
  { identifier: getNextSequenceValue("cratesId"), bottleIdentifier: 8,  noOfBottles: 12, price: 1.99,  inStock: 11 },
  { identifier: getNextSequenceValue("cratesId"), bottleIdentifier: 9,  noOfBottles: 20, price: 11.99, inStock: 13 },
  { identifier: getNextSequenceValue("cratesId"), bottleIdentifier: 12, noOfBottles: 6,  price: 10.99, inStock: 4  },
  { identifier: getNextSequenceValue("cratesId"), bottleIdentifier: 13, noOfBottles: 6,  price: 11.99, inStock: 5  },
  { identifier: getNextSequenceValue("cratesId"), bottleIdentifier: 14, noOfBottles: 20, price: 35.00, inStock: 7  },
  { identifier: getNextSequenceValue("cratesId"), bottleIdentifier: 15, noOfBottles: 12, price: 20.00, inStock: 9  }
]);






