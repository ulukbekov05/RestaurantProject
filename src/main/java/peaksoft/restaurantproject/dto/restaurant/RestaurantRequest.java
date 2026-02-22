package peaksoft.restaurantproject.dto.restaurant;

public record RestaurantRequest(
        String name,
        String location,
        String restType,
        int numberOfEmployees,
        String service
) {}
