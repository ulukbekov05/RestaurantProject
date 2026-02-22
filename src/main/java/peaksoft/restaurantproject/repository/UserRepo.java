package peaksoft.restaurantproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import peaksoft.restaurantproject.entity.User;
import peaksoft.restaurantproject.enums.ApplicationStatus;
import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    List<User> findByStatus(ApplicationStatus status);
    List<User> findByRestaurantIdAndStatus(Long restaurantId, ApplicationStatus status);
}