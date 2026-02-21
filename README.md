# E-Commerce Application - Java Dependency Test Repository

This repository contains a structured Java application demonstrating various dependency relationships and fundamental Java concepts. It was created to test dependency analysis and codebase intelligence tools.

## Project Structure

```
src/
├── interfaces/          # Foundational interfaces
│   ├── Identifiable.java
│   └── Displayable.java
├── util/               # Utility classes
│   ├── Validator.java
│   └── StringUtils.java
├── model/              # Domain models
│   ├── BaseEntity.java
│   ├── User.java
│   ├── Product.java
│   └── Order.java
├── service/            # Service layer
│   ├── UserService.java
│   ├── ProductService.java
│   └── OrderService.java
├── controller/         # Controller layer
│   ├── UserController.java
│   ├── ProductController.java
│   └── OrderController.java
└── Application.java    # Main application entry point
```

## Dependency Hierarchy

The project is organized in 5 phases, with each phase building upon the previous:

### Phase 1: Foundation (No Dependencies)

- **Validator** - Validation utilities
- **StringUtils** - String manipulation utilities
- **Identifiable** - Interface for identifiable objects
- **Displayable** - Interface for displayable objects

### Phase 2: Domain Models (Depends on Phase 1)

- **BaseEntity** → Identifiable, Displayable, Validator, StringUtils
- **User** → BaseEntity, Validator
- **Product** → BaseEntity, Validator, StringUtils
- **Order** → BaseEntity, User, Product, Validator

### Phase 3: Service Layer (Depends on Phase 1 & 2)

- **UserService** → User, Validator
- **ProductService** → Product, Validator, StringUtils
- **OrderService** → Order, User, Product, UserService, ProductService, Validator

### Phase 4: Controller Layer (Depends on Phase 1, 2 & 3)

- **UserController** → User, UserService, Validator, StringUtils
- **ProductController** → Product, ProductService, Validator, StringUtils
- **OrderController** → Order, OrderService, UserService, ProductService, Validator

### Phase 5: Application Entry (Depends on All Phases)

- **Application** → All Controllers

## Java Concepts Demonstrated

1. **Interfaces** - Identifiable, Displayable
2. **Abstract Classes** - BaseEntity
3. **Inheritance** - User, Product, Order extend BaseEntity
4. **Composition** - Order contains User and List<Product>
5. **Encapsulation** - Private fields with getters/setters
6. **Static Methods** - Utility classes (Validator, StringUtils)
7. **Singleton Pattern** - Service classes
8. **Enums** - OrderStatus
9. **Exception Handling** - Input validation and error handling
10. **Collections** - Lists, Maps
11. **Generics** - Used in collections
12. **Method Overriding** - display() and displayDetailed()

## Dependency Types

- **Import Dependencies**: Explicit imports between packages
- **Inheritance Dependencies**: Class extension (extends)
- **Implementation Dependencies**: Interface implementation (implements)
- **Composition Dependencies**: Object containment
- **Method Call Dependencies**: Service and utility method calls
- **Static Dependencies**: Static utility method calls

## Git Commits

Each phase has been committed separately for clear tracking:

1. Phase 1: Foundational utility classes and interfaces
2. Phase 2: Domain models with dependencies on Phase 1
3. Phase 3: Service layer with dependencies on models
4. Phase 4: Controller layer with dependencies on services
5. Phase 5: Main application entry with complete dependency chain

## Running the Application

```bash
# Compile all Java files
javac -d bin src/**/*.java src/*.java

# Run the application
java -cp bin Application
```

## Use Cases for Testing

This repository is ideal for testing:

- Dependency graph generation
- Circular dependency detection
- Layer violation detection
- Impact analysis (what depends on what)
- Code complexity metrics
- Architectural rule enforcement
- Refactoring impact analysis
