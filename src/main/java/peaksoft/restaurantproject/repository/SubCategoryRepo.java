package peaksoft.restaurantproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import peaksoft.restaurantproject.dto.subCategory.SubCategoryResponse;
import peaksoft.restaurantproject.entity.SubCategory;
import java.util.List;


@Repository
public interface SubCategoryRepo extends JpaRepository<SubCategory, Long> {


    @Query("""
SELECT new peaksoft.restaurantproject.dto.subCategory.SubCategoryResponse(s.id, s.name, s.category.name)
FROM SubCategory s WHERE s.category.id = :categoryId ORDER BY s.name ASC""")
    List<SubCategoryResponse> findResponsesByCategoryId(@Param("categoryId") Long categoryId);




    @Query("""
SELECT new peaksoft.restaurantproject.dto.subCategory.SubCategoryResponse( s.id, s.name, s.category.name )
         FROM SubCategory s ORDER BY s.category.name, s.name  """)
    List<SubCategoryResponse> getAllSubCategoryResponses();


    // Проверка существования подкатегории с таким именем в категории
    boolean existsByNameAndCategoryId(String name, Long categoryId);
}