package peaksoft.restaurantproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import peaksoft.restaurantproject.entity.StopList;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface StopListRepo extends JpaRepository<StopList, Long> {

    boolean existsByMenuitemIdAndDate(Long menuItemId, LocalDate date);


}