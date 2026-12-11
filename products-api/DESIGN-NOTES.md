
# Design Notes

1. Modularity: I applied the Dependency Inversion Principle by making ProductService depend on the ProductRepository interface instead of directly depending on InMemoryProductRepository.

2. Testability: Constructor injection allows ProductService to receive a mocked ProductRepository, enabling independent unit testing without starting the Spring application or using actual storage.

3. Flexibility: If the application changes from in-memory storage to database storage, a different ProductRepository implementation can be introduced without changing the ProductService business logic.
