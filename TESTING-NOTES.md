I created `DigitalProductTest`, `ProductServiceTest`, and `InMemoryProductRepositoryTest` to test product price and discount validation, service operations and exception handling, and repository ID assignment, searching, and deletion.

In `ProductServiceTest`, I mocked `ProductRepository` to isolate the service logic from the storage implementation, meaning a failing test can identify a problem in the service behaviour without depending on the actual repository.

The Maven test run completed with 18 tests passing and zero failures, while the coverage report helped identify previously untested repository methods; further testing of edge cases and any remaining uncovered lines may still be required.