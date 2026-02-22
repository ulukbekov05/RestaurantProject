package peaksoft.restaurantproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import peaksoft.restaurantproject.entity.Menuitem;
import java.util.List;

public interface MenuitemRepo extends JpaRepository<Menuitem, Long> {

    @Query("""
        SELECT m FROM Menuitem m WHERE LOWER(m.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(m.subcategory.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(m.subcategory.category.name) LIKE LOWER(CONCAT('%', :keyword, '%')) """)
    List<Menuitem> globalSearch(@Param("keyword") String keyword);

    List<Menuitem> findAllByOrderByPriceDesc();
    List<Menuitem> findAllByOrderByPriceAsc();
    List<Menuitem> findByIsVegetarian(Boolean isVegetarian);
    List<Menuitem> findByRestaurantId(Long restaurantId);
}