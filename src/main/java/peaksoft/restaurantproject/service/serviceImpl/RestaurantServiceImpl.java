package peaksoft.restaurantproject.service.serviceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.restaurant.RestaurantRequest;
import peaksoft.restaurantproject.dto.restaurant.RestaurantResponse;
import peaksoft.restaurantproject.entity.Restaurant;
import peaksoft.restaurantproject.entity.User;
import peaksoft.restaurantproject.repository.RestaurantRepo;
import peaksoft.restaurantproject.repository.UserRepo;
import peaksoft.restaurantproject.service.RestaurantService;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
@RequiredArgsConstructor
public class RestaurantServiceImpl implements RestaurantService {
    private final RestaurantRepo restaurantRepo;
    private final UserRepo userRepo;

    @Override
    public SimpleResponse createRestaurant(RestaurantRequest request) {
        if (request.numberOfEmployees() > 15) {
            return SimpleResponse.builder()
                    .httpStatus(HttpStatus.BAD_REQUEST)
                    .message("Максимальное количество сотрудников в ресторане не может превышать 15!").build();}
        Restaurant restaurant = new Restaurant();
        restaurant.setName(request.name());
        restaurant.setLocation(request.location());
        restaurant.setRestType(request.restType());
        restaurant.setNumberOfEmployees(request.numberOfEmployees());
        restaurant.setService(request.service());
        restaurantRepo.save(restaurant);

        return SimpleResponse
                .builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("Ресторан '%s' успешно создан. Максимальное количество сотрудников: %d",
                        restaurant.getName(), restaurant.getNumberOfEmployees())).build();
    }

    @Override
    public RestaurantResponse getRestaurantById(Long id) {
        return restaurantRepo.getRestaurantById(id).orElseThrow(
                () -> new NoSuchElementException(
                        String.format("Ресторан с id %d не найден", id)));
    }

    @Override
    public List<RestaurantResponse> getAllRestaurants() {
        return restaurantRepo.getAllRestaurants();
    }

    @Override
    public SimpleResponse updateRestaurant(Long id, RestaurantRequest request) {
        Restaurant restaurant = restaurantRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Ресторан с ID " + id + " не найден"));
        int currentEmployees = restaurant.getCurrentEmployeeCount();
        if (request.numberOfEmployees() < currentEmployees) {
            return SimpleResponse
                    .builder()
                    .httpStatus(HttpStatus.BAD_REQUEST)
                    .message(String.format(
                            "Нельзя уменьшить максимальное количество сотрудников до %d, так как в ресторане уже работает %d сотрудников",
                            request.numberOfEmployees(), currentEmployees)).build();}
        if (request.numberOfEmployees() > 15) {
            return SimpleResponse
                    .builder()
                    .httpStatus(HttpStatus.BAD_REQUEST)
                    .message("Максимальное количество сотрудников в ресторане не может превышать 15!")
                    .build();
        }
        restaurant.setName(request.name());
        restaurant.setLocation(request.location());
        restaurant.setRestType(request.restType());
        restaurant.setNumberOfEmployees(request.numberOfEmployees());
        restaurant.setService(request.service());
        return SimpleResponse
                .builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("Ресторан '%s' успешно обновлен", restaurant.getName())).build();
    }

    @Override
    public SimpleResponse deleteRestaurant(Long id) {
        if (!restaurantRepo.existsById(id)) {
            throw new NoSuchElementException(String.format("Ресторан с id %d не найден", id));}
        restaurantRepo.deleteById(id);
        return SimpleResponse
                .builder().httpStatus(HttpStatus.OK)
                .message("Ресторан с id: " + id + " успешно удален").build();
    }



}