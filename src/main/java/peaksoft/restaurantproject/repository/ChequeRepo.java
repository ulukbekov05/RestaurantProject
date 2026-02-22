package peaksoft.restaurantproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import peaksoft.restaurantproject.entity.Cheque;
import java.time.LocalDate;
import java.util.List;

public interface ChequeRepo extends JpaRepository<Cheque, Long> {

    @Query("SELECT c FROM Cheque c WHERE c.user.id = :waiterId AND c.createdAt = :date")
    List<Cheque> findByWaiterIdAndDate(@Param("waiterId") Long waiterId, @Param("date") LocalDate date);

    @Query("SELECT c FROM Cheque c WHERE c.user.restaurant.id = :restaurantId AND c.createdAt = :date")
    List<Cheque> findByRestaurantIdAndDate(@Param("restaurantId") Long restaurantId, @Param("date") LocalDate date);
}