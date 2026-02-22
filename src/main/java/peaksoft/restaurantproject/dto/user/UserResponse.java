package peaksoft.restaurantproject.dto.user;


import peaksoft.restaurantproject.enums.Role;

public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        Role role,
        int experience,
        String restaurantName
) {}
