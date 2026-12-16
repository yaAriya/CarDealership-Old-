# Car Dealership — Java Practice Project

A small Java console project for working with transport data: cars, planes and other vehicles. It is a training project. The code lives in the branch `additional_branch`.

## What the project does
- Keeps transport data in `Transport`, `Car`, `Plane` and other entity classes.
- Creates test data with `Initializer` and prints it with `Printer`.
- Uses services (`CarService`, `PlaneService`, `TransportService`) for CRUD: create, search by ID, update and delete.
- Sorts objects with comparators; the `first-task` branch also has filters by power and passenger seats.

## Technologies and patterns
1. **Java and OOP**: classes, interfaces, inheritance, `equals()`, `hashCode()`, `toString()`.
2. **Stream API**: `filter()` and `findAny()` for search.
3. **Collections**: `ArrayList`, `sort()`.
4. **Comparators**: Strategy pattern for different sort orders.
5. **Exceptions**: custom `ServiceException` for service errors.
6. **Cloneable**: `clone()` for safe object copies.
7. **Singleton**: one instance of services, printer and initializer.
8. **Tools**: Git branches, IntelliJ IDEA.

Code style: no repeated code (DRY), clear names, simple service layer.

## How to run
The actual code is in the branch `additional_branch`. No build tool is needed.

```bash
git checkout additional_branch
cd src
javac -d out src/main/Main.java
java -cp out src.main.Main
```

Or open the project in IntelliJ IDEA and run `src/main/Main.java`.

