# Design Notes – Tutorial 7

1. **Modularity:** I applied the Dependency Inversion Principle by making `ProductService.java` depend on the `ProductRepository` interface instead of directly depending on `InMemoryProductRepository.java`.

2. **Testability:** I can now test `ProductService` using a mock implementation of `ProductRepository`, allowing me to test service functionality without relying on the actual in-memory storage.

3. **Database replacement:** If the application moves to a database, I can replace `InMemoryProductRepository.java` with a database-backed implementation of `ProductRepository` without changing the storage-related logic in `ProductService.java` or the endpoints in `ProductController.java`.