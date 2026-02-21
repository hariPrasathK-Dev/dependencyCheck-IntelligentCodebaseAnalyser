# Dependency Map

## Complete Dependency Graph

```
Application
    ├── UserController
    │   ├── User
    │   │   ├── BaseEntity
    │   │   │   ├── Identifiable (interface)
    │   │   │   ├── Displayable (interface)
    │   │   │   ├── Validator
    │   │   │   └── StringUtils
    │   │   └── Validator
    │   ├── UserService
    │   │   ├── User (see above)
    │   │   └── Validator
    │   ├── Validator
    │   └── StringUtils
    │
    ├── ProductController
    │   ├── Product
    │   │   ├── BaseEntity (see above)
    │   │   ├── Validator
    │   │   └── StringUtils
    │   ├── ProductService
    │   │   ├── Product (see above)
    │   │   ├── Validator
    │   │   └── StringUtils
    │   ├── Validator
    │   └── StringUtils
    │
    └── OrderController
        ├── Order
        │   ├── BaseEntity (see above)
        │   ├── User (see above)
        │   ├── Product (see above)
        │   └── Validator
        ├── OrderService
        │   ├── Order (see above)
        │   ├── User (see above)
        │   ├── Product (see above)
        │   ├── UserService (see above)
        │   ├── ProductService (see above)
        │   └── Validator
        ├── UserService (see above)
        ├── ProductService (see above)
        └── Validator
```

## Layer Dependency Summary

| Layer                    | Depends On | Files                                              |
| ------------------------ | ---------- | -------------------------------------------------- |
| **Layer 0: Foundation**  | None       | Validator, StringUtils, Identifiable, Displayable  |
| **Layer 1: Models**      | Layer 0    | BaseEntity, User, Product, Order                   |
| **Layer 2: Services**    | Layers 0-1 | UserService, ProductService, OrderService          |
| **Layer 3: Controllers** | Layers 0-2 | UserController, ProductController, OrderController |
| **Layer 4: Application** | All Layers | Application                                        |

## Dependency Statistics

### Total Dependencies per File

1. **Application.java**: 3 direct dependencies (all controllers)
2. **OrderController.java**: 5 dependencies → Order, OrderService, UserService, ProductService, Validator
3. **ProductController.java**: 4 dependencies → Product, ProductService, Validator, StringUtils
4. **UserController.java**: 4 dependencies → User, UserService, Validator, StringUtils
5. **OrderService.java**: 6 dependencies → Order, User, Product, UserService, ProductService, Validator
6. **ProductService.java**: 3 dependencies → Product, Validator, StringUtils
7. **UserService.java**: 2 dependencies → User, Validator
8. **Order.java**: 4 dependencies → BaseEntity, User, Product, Validator
9. **Product.java**: 3 dependencies → BaseEntity, Validator, StringUtils
10. **User.java**: 2 dependencies → BaseEntity, Validator
11. **BaseEntity.java**: 4 dependencies → Identifiable, Displayable, Validator, StringUtils
12. **Validator.java**: 0 dependencies (foundation)
13. **StringUtils.java**: 0 dependencies (foundation)
14. **Identifiable.java**: 0 dependencies (foundation)
15. **Displayable.java**: 0 dependencies (foundation)

## Dependency Patterns

### Most Depended Upon Classes

1. **Validator** - Used by 11 files
2. **BaseEntity** - Used by 3 model classes
3. **StringUtils** - Used by 6 files
4. **User** - Used by 4 files
5. **Product** - Used by 4 files

### Dependency Types Demonstrated

1. **Interface Implementation**
   - BaseEntity implements Identifiable, Displayable

2. **Class Inheritance**
   - User extends BaseEntity
   - Product extends BaseEntity
   - Order extends BaseEntity

3. **Composition**
   - Order HAS-A User (customer)
   - Order HAS-A List<Product> (products)
   - Services contain Maps of domain objects

4. **Static Method Dependencies**
   - All classes use Validator static methods
   - Many classes use StringUtils static methods

5. **Singleton Pattern Dependencies**
   - Controllers depend on Service singletons
   - OrderService depends on UserService and ProductService singletons

6. **Enum Dependencies**
   - Order.OrderStatus (inner enum)

## Complexity Metrics

- **Total Files**: 15 Java files
- **Total Lines of Code**: ~1000+ lines
- **Maximum Dependency Depth**: 4 layers
- **Circular Dependencies**: None
- **Layer Violations**: None

## Test Scenarios for Dependency Analysis

1. **Forward Dependency Tracking**: Starting from Application, trace all dependencies
2. **Reverse Dependency Tracking**: Find all files that depend on Validator
3. **Impact Analysis**: What files are affected if User.java is modified?
4. **Layer Validation**: Ensure no lower layers depend on higher layers
5. **Circular Dependency Detection**: Verify no circular dependencies exist
6. **Unused Code Detection**: Check if all created files are actually used
