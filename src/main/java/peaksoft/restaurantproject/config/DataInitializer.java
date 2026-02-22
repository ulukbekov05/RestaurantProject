package peaksoft.restaurantproject.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import peaksoft.restaurantproject.entity.User;
import peaksoft.restaurantproject.enums.ApplicationStatus;
import peaksoft.restaurantproject.enums.Role;
import peaksoft.restaurantproject.repository.UserRepo;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepo userRepo;

    @Override
    public void run(String... args) {
        if (userRepo.findByEmail("admin@restaurant.com").isEmpty()) {

            User admin = new User();
            admin.setFirstName("Admin");
            admin.setLastName("Adminov");
            admin.setDateOfBirth(LocalDate.of(1990, 1, 1));
            admin.setEmail("admin@restaurant.com");
            admin.setPassword("admin123");
            admin.setPhoneNumber("+996555123456");
            admin.setRole(Role.ADMIN);
            admin.setExperience(0);
            admin.setRestaurant(null);
            admin.setStatus(ApplicationStatus.APPROVED);
            userRepo.save(admin);
            }
    }
}