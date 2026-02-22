package peaksoft.restaurantproject.service;

import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.restaurant.RestaurantRequest;
import peaksoft.restaurantproject.dto.restaurant.RestaurantResponse;

import java.util.List;

public interface RestaurantService {
    SimpleResponse createRestaurant(RestaurantRequest request);
    RestaurantResponse getRestaurantById(Long id);
    List<RestaurantResponse> getAllRestaurants();
    SimpleResponse updateRestaurant(Long id, RestaurantRequest request);
    SimpleResponse deleteRestaurant(Long id);
}
