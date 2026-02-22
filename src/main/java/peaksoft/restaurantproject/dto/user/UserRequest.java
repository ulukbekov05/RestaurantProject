package peaksoft.restaurantproject.dto.user;


import peaksoft.restaurantproject.enums.Role;

import java.time.LocalDate;

public record UserRequest(
        String firstName,
        String lastName,
        LocalDate dateOfBirth,
        String email,
        String password,
        String phoneNumber,
        Role role,
        int experience,
        Long restaurantId
) {}


