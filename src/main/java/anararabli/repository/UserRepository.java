package anararabli.repository;

import anararabli.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    boolean existsById(Long id);
    Optional<User> findById(Long id);
    User save(User user);
}
