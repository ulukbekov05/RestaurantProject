package peaksoft.restaurantproject.api;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.user.UserRequest;
import peaksoft.restaurantproject.dto.user.UserResponse;
import peaksoft.restaurantproject.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserApi {

    private final UserService userService;

    @PostMapping("/apply")
    public SimpleResponse applyForJob(@RequestBody UserRequest request) {
        return userService.applyForJob(request);
    }

    @GetMapping("/pending")
    public List<UserResponse> getPendingApplications() {
        return userService.getPendingApplications();
    }

    @PostMapping("/{id}/approve")
    public SimpleResponse approveApplication(@PathVariable Long id) {
        return userService.approveApplication(id);
    }

    @DeleteMapping("/{id}/reject")
    public SimpleResponse rejectApplication(@PathVariable Long id) {
        return userService.rejectApplication(id);
    }

    @PreAuthorize("hasAnyAuthority('ADMIN')")
    @PostMapping
    public SimpleResponse createEmployee(@RequestBody UserRequest request) {
        return userService.createEmployee(request);
    }

    @PreAuthorize("hasAnyAuthority('ADMIN')")
    @GetMapping
    public List<UserResponse> getAllEmployees() {
        return userService.getAllEmployees();
    }

    @GetMapping("/by-restaurant/{restaurantId}")
    public List<UserResponse> getEmployeesByRestaurant(@PathVariable Long restaurantId) {
        return userService.getEmployeesByRestaurant(restaurantId);
    }

    @GetMapping("/{id}")
    public UserResponse getEmployeeById(@PathVariable Long id) {
        return userService.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public SimpleResponse updateEmployee(@PathVariable Long id, @RequestBody UserRequest request) {
        return userService.updateEmployee(id, request);
    }

    @DeleteMapping("/{id}")
    public SimpleResponse deleteEmployee(@PathVariable Long id) {
        return userService.deleteEmployee(id);
    }
}