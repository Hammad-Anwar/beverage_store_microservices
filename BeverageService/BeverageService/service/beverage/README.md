# JAX-RS Samples

*Sample projects using JAX-RS technologies.*

Use `gradlew run` to start the JAX-RS server.
The server is available at `localhost:9998` per default. 
This can be configured via `src/main/resources/config.properties`.

The following resources are available:

`GET /beverages/bottles`  
`GET /beverages/crates`
Returns all available famous cats.  
Implementation inside `ReadAll.java`.
