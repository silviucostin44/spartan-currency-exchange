# Spartan Currency Exchange Application

## Setup and Prerequisites

* JDK 20 (Java 20)

## How to run

* Build:

```
 linux: javac -d out src/*.java src/*/*.java src/*/*/*.java
 
 win (PowerShell): javac -d out (Get-ChildItem -Path src -Filter "*.java" -Recurse).FullName
```

* Run:

```
 java -cp out ExchangeApp 10 25 100
```

## Implementation Details

The application is based in the ExchangeApp class, which contains the main method. The testing inputs are passed as
command-line arguments.

The structure follows the OOP principles for better organization, maintainability and extendability providing separation
of concerns and modularity.

