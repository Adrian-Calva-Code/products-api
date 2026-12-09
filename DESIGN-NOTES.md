## Tutorial 7 — Why the repository refactor

**Modularity:** I applied dependency inversion: `ProductService.java` holds only a `ProductRepository` field (the interface), while the `Map<Long, Product>` store, the `nextId` counter and the seed data all live in `repository/InMemoryProductRepository.java`, so `ProductController` talks only to `ProductService` and neither of them names the class that stores the products.

**Testability:** Because `ProductService` now receives its `ProductRepository` through its constructor instead of building its own `ArrayList`, a test can call `new ProductService(fakeRepository)` with a hand-written fake and check that `findById(999L)` throws `ProductNotFoundException`, which was impossible in Lecture 6 when the list and seed products were hard-coded inside the service.

**Swap test:** Moving to a database would only mean adding a new class such as `JdbcProductRepository` that implements the four methods of `ProductRepository` (`findAll`, `findById`, `save`, `delete`), while `ProductService.java`, `ProductController.java` and the `Product`, `DigitalProduct`, `PhysicalProduct` and `Discountable` model classes would not change at all. 

---
