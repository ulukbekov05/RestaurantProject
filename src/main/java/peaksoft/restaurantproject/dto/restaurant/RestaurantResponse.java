package peaksoft.restaurantproject.dto.restaurant;

public record RestaurantResponse(
        Long id,
        String name,
        String location,
        String restType,
        int numberOfEmployees,
        String service,
        int currentEmployeeCount,
        boolean hasVacancy,
        int availablePositions
) {}