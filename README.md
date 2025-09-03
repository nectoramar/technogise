
# Snakes & Ladders Game

This is a simple console-based Snakes & Ladders game in Java.

## How to run the program

### Prerequisites
- Java 8 or higher installed on your machine.
- Maven (optional, for building the project).

### Running the game
1. Clone or download the repository.
2. Open a terminal and navigate to the project directory.
3. Before running the game, execute the following command to build the project and install the dependencies:
```
mvn clean install
```
4. To run the game, execute the following command:
   ```
   mvn exec:java -Dexec.mainClass="com.example.snl.GameRunner"
   ```

### Running the tests
5. To run unit tests for the game logic, use Maven to execute the tests:
```
mvn test
```
