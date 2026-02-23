# JSON Database
A multithreaded server-client application that simulates a remote JSON database. It supports complex data structures, file persistence, and concurrent request handling.

## Table of Contents
* [General Info](#general-information)
* [Technologies Used](#technologies-used)
* [Features](#features)
* [Setup](#setup)
* [Building the application](#building-the-application)
* [Usage](#usage)
* [Testing](#testing)
* [Author](#author)

## General Information
The main purpose of this project is to:
- Provide a remote storage system where a client can perform CRUD operations via network sockets.
- Implement a thread-safe environment allowing multiple clients to read data simultaneously while ensuring data integrity during writes.
- Support nested JSON objects, allowing users to target specific fields within a complex hierarchy using path-based keys.

## Technologies Used
- **Java 21** - Core language
- **Gradle** - Build automation tool
- **Gson** - For JSON serialization, deserialization, and handling complex tree structures.
- **JCommander** - For parsing command-line arguments in the client application.

## Features
- **Remote CRUD Operations**: Support for `set`, `get`, and `delete` commands over the network.
- **Complex JSON Support**: Ability to store and retrieve not just strings, but entire objects, arrays, and numbers.
- **Nested Key Access**: Use of JSON arrays as keys to navigate through nested objects.
- **File Persistence**: Automatic database synchronization to a `db.json` file on the server.
- **Concurrency**: A multi-threaded server capable of handling multiple client connections simultaneously using a thread pool.
- **Batch Requests**: The client can send pre-formatted JSON request files using the `-in` argument.

## Setup
1. Ensure you have **Java 21** installed.
2. Clone the project files to your local machine.
3. The project uses the **Gradle Wrapper**, so no local Gradle installation is required.

## Building the application
To build the project and generate the executable files, run the following command in the root directory:

```bash
./gradlew clean build
```

## Usage
### 1. Start the Server
Run the server first so it can listen for incoming client connections:
```bash
java -cp server/build/classes/java/main server.Main
```

### 2. Run the Client
You can interact with the database using command-line arguments:
```bash
# Setting a nested value
java -cp client/build/classes/java/main client.Main -t set -k '["person", "name"]' -v "John"

# Getting a value
java -cp client/build/classes/java/main client.Main -t get -k '["person", "name"]'

# Using a request file
java -cp client/build/classes/java/main client.Main -in deleteRequest.json
```

### 3. Shutting Down
To safely terminate the server, send an `exit` command from the client:
```bash
java -cp client/build/classes/java/main client.Main -t exit
```

## Testing
The project includes automated tests to verify network communication and database logic. Run them using:

```bash
./gradlew test
```

## Author
Project developed by **Jakub Podsadowski**