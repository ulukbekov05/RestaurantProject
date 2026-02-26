package peaksoft.restaurantproject.service;

import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.user.UserRequest;
import peaksoft.restaurantproject.dto.user.UserResponse;
import peaksoft.restaurantproject.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    SimpleResponse applyForJob(UserRequest request);
    List<UserResponse> getPendingApplications();
    SimpleResponse approveApplication(Long userId);
    SimpleResponse rejectApplication(Long userId);
    SimpleResponse createEmployee(UserRequest request);
    List<UserResponse> getAllEmployees();
    UserResponse getEmployeeById(Long id);
    List<UserResponse> getEmployeesByRestaurant(Long restaurantId);
    SimpleResponse updateEmployee(Long id, UserRequest request);
    SimpleResponse deleteEmployee(Long id);
}