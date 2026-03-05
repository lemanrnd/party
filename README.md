# Orbitant Party Management

# About
Party Management includes the model definition as well as all available operations. Possible actions are creating, updating and retrieving parties (individuals or organizations), including filtering.

Party is an abstract concept that represents an individual (person) or an organization that has any kind of relation with the enterprise.

Party is created to record an individual or an organization before the assignment of any role.

Party API manages the following data resource:
Individual
    • Individual represents a single human being (a man, woman or child). The individual can be a customer, an employee or any other person that the organization needs to store information about.
Organization
    • Organization represents a group of people identified by shared interests or purpose. Examples include business, department and enterprise. Because of the complex nature of many businesses, both organizations and organization units are represented by the same data.

Party API performs the following operations on individuals and organizations:
    • Retrieval of an individual or an organization
    • List a collection of individuals or organization depending on filter criteria
    • Partial update of an individual or an organization
    • Creation of an individual or an organization
    • Deletion of an individual or an organization
    • Notification of events relating to an individual or an organization.

## Requirements

For building and running the application you need:

- [JDK 1.8](http://www.oracle.com/technetwork/java/javase/downloads/jdk8-downloads-2133151.html)
- [Maven 3](https://maven.apache.org)

## Running the application locally

There are several ways to run a Spring Boot application on your local machine. One way is to execute the `main` method in the `PartyManagementApplication` class from your IDE.

Alternatively you can use the [Spring Boot Maven plugin](https://docs.spring.io/spring-boot/docs/current/reference/html/build-tool-plugins-maven-plugin.html) like so:

```shell
mvn spring-boot:run
```
## Access

```shell
http://localhost:8092/tmf-api/party/v4/
```
## Tests

Postman *CTK* tests are located under
> src/main/resources/ctk.

Schema Validation files are located under
> src/main/resources/static/schemas
