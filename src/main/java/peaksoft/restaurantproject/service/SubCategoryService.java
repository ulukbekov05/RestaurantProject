package peaksoft.restaurantproject.service;

import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.subCategory.SubCategoryRequest;
import peaksoft.restaurantproject.dto.subCategory.SubCategoryResponse;
import java.util.List;
import java.util.Map;

public interface SubCategoryService {
    SimpleResponse createSubCategory(SubCategoryRequest request);
    SubCategoryResponse getSubCategoryById(Long id);
    List<SubCategoryResponse> getAllSubCategories();
    List<SubCategoryResponse> findResponsesByCategoryId(Long categoryId);
    Map<String, List<SubCategoryResponse>> getSubCategoriesGroupedByCategory();
    SimpleResponse updateSubCategory(Long id, SubCategoryRequest request);
    SimpleResponse deleteSubCategory(Long id);
}