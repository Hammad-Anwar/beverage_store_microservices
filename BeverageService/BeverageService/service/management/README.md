# JAX-RS Samples

*Sample projects using JAX-RS technologies.*

Use `gradlew run` to start the JAX-RS server.
The server is available at `localhost:9997` per default. 
This can be configured via `src/main/resources/config.properties`.

The following resources are available:

`GET /beverages/bottles`
`GET /beverages/crates`
Returns all available famous cats.  
Implementation inside `ReadAll.java`.

`GET /beverages/bottles/1`
`GET /beverages/crates/1`  
Returns a famous cat via its identifier.  
Implementation inside `ReadSingle.java`.


`POST /beverages/bottles`
`POST /beverages/crates`
Adds a new cat to the list of famous cats.  
Implementation inside `Create.java`.

`PUT /beverages/bottles/1`
`PUT /beverages/crates/1`
Updates the attributes of an existing famous cat.   
Implementation inside `Update.java`.

`DELETE /beverages/bottles/1`
`DELETE /beverages/crates/1`
Deletes an existing famous cat via its id.  
Implementation inside `Delete.java`.