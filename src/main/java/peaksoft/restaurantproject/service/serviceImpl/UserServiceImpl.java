package peaksoft.restaurantproject.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.user.UserRequest;
import peaksoft.restaurantproject.dto.user.UserResponse;
import peaksoft.restaurantproject.entity.Restaurant;
import peaksoft.restaurantproject.entity.User;
import peaksoft.restaurantproject.enums.ApplicationStatus;
import peaksoft.restaurantproject.enums.Role;
import peaksoft.restaurantproject.repository.RestaurantRepo;
import peaksoft.restaurantproject.repository.UserRepo;
import peaksoft.restaurantproject.service.UserService;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final RestaurantRepo restaurantRepo;

    private void validateUserRequest(UserRequest request, boolean isNewUser) {
        if (request.firstName() == null || request.firstName().isBlank())
            throw new IllegalArgumentException("Аты бош болбошу керек");
        if (request.lastName() == null || request.lastName().isBlank())
            throw new IllegalArgumentException("Фамилиясы бош болбошу керек");
        if (request.dateOfBirth() == null)
            throw new IllegalArgumentException("Туулган күнү бош болбошу керек");
        if (request.email() == null || request.email().isBlank())
            throw new IllegalArgumentException("Email бош болбошу керек");
        if (request.password() == null || request.password().length() <= 4)
            throw new IllegalArgumentException("Пароль 4 символдон узун болушу керек");
        if (request.phoneNumber() == null || request.phoneNumber().isBlank())
            throw new IllegalArgumentException("Телефон номери бош болбошу керек");
        if (request.role() == null)
            throw new IllegalArgumentException("Роль бош болбошу керек");
        if (request.restaurantId() == null)
            throw new IllegalArgumentException("Ресторан ID бош болбошу керек");

        if (isNewUser && userRepo.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Мындай email менен колдонуучу бар");
        }

        String phoneRegex = "^(\\+996|0)\\d{9}$";
        if (!Pattern.matches(phoneRegex, request.phoneNumber())) {
            throw new IllegalArgumentException("Телефон номери туура эмес (мис: +996555123456)");
        }

        int age = Period.between(request.dateOfBirth(), LocalDate.now()).getYears();

        if (request.role() == Role.CHEF) {
            if (age < 25 || age > 45)
                throw new IllegalArgumentException("Повардын жашы 25-45 арасында болушу керек");
        } else if (request.role() == Role.WHITER) {
            if (age < 18 || age > 30)
                throw new IllegalArgumentException("Официанттын жашы 18-30 арасында болушу керек");
        }

        if (request.role() == Role.CHEF && request.experience() < 2) {
            throw new IllegalArgumentException("Повардын стажы 2 жылдан кем болбошу керек");
        }
        if (request.role() == Role.WHITER && request.experience() < 1) {
            throw new IllegalArgumentException("Официанттын стажы 1 жылдан кем болбошу керек");
        }
    }

    private UserResponse toResponse(User user) {
        String restaurantName = (user.getRestaurant() != null) ? user.getRestaurant().getName() : null;
        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getRole(),
                user.getExperience(),
                restaurantName
        );
    }

    @Override
    public SimpleResponse applyForJob(UserRequest request) {
        validateUserRequest(request, true);

        Restaurant restaurant = restaurantRepo.findById(request.restaurantId())
                .orElseThrow(() -> new NoSuchElementException("Ресторан табылган жок"));
        User user = new User();
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setDateOfBirth(request.dateOfBirth());
        user.setEmail(request.email());
        user.setPassword(request.password());
        user.setPhoneNumber(request.phoneNumber());
        user.setRole(request.role());
        user.setExperience(request.experience());
        user.setRestaurant(restaurant);
        user.setStatus(ApplicationStatus.PENDING);
        userRepo.save(user);
        return new SimpleResponse(HttpStatus.OK, "Заявка жиберилди, админдин жообун күтүңүз");
    }

    @Override
    public List<UserResponse> getPendingApplications() {
        return userRepo.findByStatus(ApplicationStatus.PENDING).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SimpleResponse approveApplication(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("Колдонуучу табылган жок"));
        if (user.getStatus() != ApplicationStatus.PENDING) {
            throw new IllegalArgumentException("Бул заявка күтүү статусунда эмес");
        }
        user.setStatus(ApplicationStatus.APPROVED);
        return new SimpleResponse(HttpStatus.OK, "Заявка кабыл алынды");
    }

    @Override
    public SimpleResponse rejectApplication(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("Колдонуучу табылган жок"));
        if (user.getStatus() != ApplicationStatus.PENDING) {
            throw new IllegalArgumentException("Бул заявка күтүү статусунда эмес");}
        userRepo.delete(user);
        return new SimpleResponse(HttpStatus.OK, "Заявка четке кагылды жана өчүрүлдү");
    }

    @Override
    public SimpleResponse createEmployee(UserRequest request) {
        validateUserRequest(request, true);
        Restaurant restaurant = restaurantRepo.findById(request.restaurantId())
                .orElseThrow(() -> new NoSuchElementException("Ресторан табылган жок"));
        User user = new User();
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setDateOfBirth(request.dateOfBirth());
        user.setEmail(request.email());
        user.setPassword(request.password());
        user.setPhoneNumber(request.phoneNumber());
        user.setRole(request.role());
        user.setExperience(request.experience());
        user.setRestaurant(restaurant);
        user.setStatus(ApplicationStatus.APPROVED);

        userRepo.save(user);
        return new SimpleResponse(HttpStatus.OK, "Кызматкер түзүлдү");
    }

    @Override
    public List<UserResponse> getAllEmployees() {
        return userRepo.findByStatus(ApplicationStatus.APPROVED).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse getEmployeeById(Long id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Колдонуучу табылган жок"));
        if (user.getStatus() != ApplicationStatus.APPROVED) {
            throw new NoSuchElementException("Колдонуучу бекитиле элек");
        }
        return toResponse(user);
    }

    @Override
    public List<UserResponse> getEmployeesByRestaurant(Long restaurantId) {
        return userRepo.findByRestaurantIdAndStatus(restaurantId, ApplicationStatus.APPROVED).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SimpleResponse updateEmployee(Long id, UserRequest request) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Колдонуучу табылган жок"));
        if (user.getStatus() != ApplicationStatus.APPROVED) {
            throw new IllegalArgumentException("Бекитилген колдонуучуну гана жаңыртса болот");
        }

        if (!user.getEmail().equals(request.email()) && userRepo.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Мындай email менен колдонуучу бар");
        }

        if (request.firstName() != null) user.setFirstName(request.firstName());
        if (request.lastName() != null) user.setLastName(request.lastName());
        if (request.dateOfBirth() != null) {
            int age = Period.between(request.dateOfBirth(), LocalDate.now()).getYears();
            if (user.getRole() == Role.CHEF && (age < 25 || age > 45))
                throw new IllegalArgumentException("Повардын жашы туура эмес");
            if (user.getRole() == Role.WHITER && (age < 18 || age > 30))
                throw new IllegalArgumentException("Официанттын жашы туура эмес");
            user.setDateOfBirth(request.dateOfBirth());
        }
        if (request.email() != null) user.setEmail(request.email());
        if (request.password() != null) {
            if (request.password().length() <= 4)
                throw new IllegalArgumentException("Пароль узун болушу керек");
            user.setPassword(request.password());
        }
        if (request.phoneNumber() != null) {
            String phoneRegex = "^(\\+996|0)\\d{9}$";
            if (!Pattern.matches(phoneRegex, request.phoneNumber()))
                throw new IllegalArgumentException("Телефон номери туура эмес");
            user.setPhoneNumber(request.phoneNumber());
        }
        if (request.role() != null) {
            if (request.role() == Role.CHEF && user.getExperience() < 2)
                throw new IllegalArgumentException("Повардын стажы 2+ болушу керек");
            if (request.role() == Role.WHITER && user.getExperience() < 1)
                throw new IllegalArgumentException("Официанттын стажы 1+ болушу керек");
            user.setRole(request.role());
        }
        if (request.experience() != 0) {
            if (user.getRole() == Role.CHEF && request.experience() < 2)
                throw new IllegalArgumentException("Повардын стажы 2+ болушу керек");
            if (user.getRole() == Role.WHITER && request.experience() < 1)
                throw new IllegalArgumentException("Официанттын стажы 1+ болушу керек");
            user.setExperience(request.experience());
        }
        if (request.restaurantId() != null) {
            Restaurant restaurant = restaurantRepo.findById(request.restaurantId())
                    .orElseThrow(() -> new NoSuchElementException("Ресторан табылган жок"));
            user.setRestaurant(restaurant);}
        return new SimpleResponse(HttpStatus.OK, "Кызматкер жаңыртылды");
    }

    @Override
    public SimpleResponse deleteEmployee(Long id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Колдонуучу табылган жок"));
        if (user.getStatus() != ApplicationStatus.APPROVED) {
            throw new IllegalArgumentException("Бекитилген колдонуучуну гана өчүрсө болот");}
        userRepo.delete(user);
        return new SimpleResponse(HttpStatus.OK, "Кызматкер өчүрүлдү");
    }
}