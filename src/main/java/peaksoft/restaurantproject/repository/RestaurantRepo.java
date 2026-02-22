package peaksoft.restaurantproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import peaksoft.restaurantproject.dto.restaurant.RestaurantResponse;
import peaksoft.restaurantproject.entity.Restaurant;

import java.util.List;
import java.util.Optional;

@Repository
public interface RestaurantRepo extends JpaRepository<Restaurant, Long> {



    Optional<RestaurantResponse> getRestaurantById( Long id);

    @Query("""
    SELECT new peaksoft.restaurantproject.dto.restaurant.RestaurantResponse(
        r.id,
        r.name,
        r.location,
        r.restType,
        r.numberOfEmployees,
        r.service,
        SIZE(r.users),
        CASE WHEN SIZE(r.users) < r.numberOfEmployees THEN true ELSE false END,
        r.numberOfEmployees - SIZE(r.users))
    FROM Restaurant r""")
    List<RestaurantResponse> getAllRestaurants();




}