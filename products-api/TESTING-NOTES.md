
# Testing Notes

1. DigitalProductTest checks price validation and discount boundary conditions, while ProductServiceTest checks product retrieval, saving, deletion and exception handling.

2. ProductServiceTest uses a mocked ProductRepository to isolate the service, meaning failures can identify problems in service logic without depending on the actual storage implementation.

3. InMemoryProductRepositoryTest checks ID assignment, product retrieval and deletion, while the coverage report is used to identify code that still needs testing.
