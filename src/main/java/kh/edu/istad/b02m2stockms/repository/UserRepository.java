package kh.edu.istad.b02m2stockms.repository;

import kh.edu.istad.b02m2stockms.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
//    native SQL Query vs Jpa
    @Query(
            value = """
            SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END
            FROM User u
            WHERE u.username = ?1
            """,
            nativeQuery = false)
    boolean checkUsername(String username);

    boolean existsByUsername(String username);
    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);
    List<User> findByIsActive(Boolean isActive);
}
