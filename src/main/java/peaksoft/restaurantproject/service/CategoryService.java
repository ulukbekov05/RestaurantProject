package peaksoft.restaurantproject.service;

import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.category.CategoryRequest;
import peaksoft.restaurantproject.dto.category.CategoryResponse;

import java.util.List;

public interface CategoryService {

    SimpleResponse save(CategoryRequest request);
    List<CategoryResponse> findAll();
    CategoryResponse findById(Long id);
    SimpleResponse update(Long id, CategoryRequest request);
    SimpleResponse delete(Long id);
}
