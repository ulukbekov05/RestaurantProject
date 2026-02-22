package peaksoft.restaurantproject.api;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.subCategory.SubCategoryRequest;
import peaksoft.restaurantproject.dto.subCategory.SubCategoryResponse;
import peaksoft.restaurantproject.service.SubCategoryService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/subcategories")
@RequiredArgsConstructor
public class SubCategoryApi {

    private final SubCategoryService subCategoryService;

    @PostMapping
    public SimpleResponse createSubCategory(@RequestBody SubCategoryRequest request) {
        return subCategoryService.createSubCategory(request);
    }

    @GetMapping
    public List<SubCategoryResponse> getAllSubCategories() {
        return subCategoryService.getAllSubCategories();
    }

    @GetMapping("/{id}")
    public SubCategoryResponse getSubCategoryById(@PathVariable Long id) {
        return subCategoryService.getSubCategoryById(id);
    }

    @GetMapping("/by-category/{categoryId}")
    public List<SubCategoryResponse> getSubCategoriesByCategoryId(@PathVariable Long categoryId) {
        return subCategoryService.findResponsesByCategoryId(categoryId);
    }



    @GetMapping("/grouped-by-category")
    public Map<String, List<SubCategoryResponse>> getSubCategoriesGroupedByCategory() {
        return subCategoryService.getSubCategoriesGroupedByCategory();
    }

    @PutMapping("/{id}")
    public SimpleResponse updateSubCategory(
            @PathVariable Long id,
            @RequestBody SubCategoryRequest request) {
        return subCategoryService.updateSubCategory(id, request);
    }


    @DeleteMapping("/{id}")
    public SimpleResponse deleteSubCategory(@PathVariable Long id) {
        return subCategoryService.deleteSubCategory(id);
    }
}