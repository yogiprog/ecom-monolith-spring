# Repository Layer

Each repository extends `JpaRepository<Entity, ID>` and provides CRUD operations.  
Custom query methods are included where useful.

---

## Exmaple UserRepository
```java
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
}