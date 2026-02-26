package peaksoft.restaurantproject.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.subCategory.SubCategoryRequest;
import peaksoft.restaurantproject.dto.subCategory.SubCategoryResponse;
import peaksoft.restaurantproject.entity.Category;
import peaksoft.restaurantproject.entity.SubCategory;
import peaksoft.restaurantproject.repository.CategoryRepo;
import peaksoft.restaurantproject.repository.SubCategoryRepo;
import peaksoft.restaurantproject.service.SubCategoryService;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SubCategoryServiceImpl implements SubCategoryService {

    private final SubCategoryRepo subCategoryRepo;
    private final CategoryRepo categoryRepo;

    @Override
    public SimpleResponse createSubCategory(SubCategoryRequest request) {
        if (request.categoryId() == null) {
            return SimpleResponse.builder()
                    .httpStatus(HttpStatus.BAD_REQUEST)
                    .message("Category ID бош болбошу керек").build();}
        Category category = categoryRepo.findById(request.categoryId())
                .orElseThrow(() -> new NoSuchElementException("Категория табылган жок"));

        if (subCategoryRepo.existsByNameAndCategoryId(request.name(), request.categoryId())) {
            return SimpleResponse.builder()
                    .httpStatus(HttpStatus.CONFLICT)
                    .message("Бул аталыштагы подкатегория бар").build();}
        SubCategory subCategory = new SubCategory();

        subCategory.setName(request.name());
        subCategory.setCategory(category);
        subCategoryRepo.save(subCategory);

        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Подкатегория ийгиликтүү түзүлдү").build();}


    @Override
    public SubCategoryResponse getSubCategoryById(Long id) {
        SubCategory subCategory = subCategoryRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Подкатегория с ID " + id + " не найдена"));
        return new SubCategoryResponse(
                subCategory.getId(),
                subCategory.getName(),
                subCategory.getCategory().getName());
    }

    @Override
    public List<SubCategoryResponse> getAllSubCategories() {
        return subCategoryRepo.getAllSubCategoryResponses();
    }

    @Override
    public List<SubCategoryResponse> findResponsesByCategoryId(Long categoryId) {
        if (!categoryRepo.existsById(categoryId)) {
            throw new NoSuchElementException("Категория табылган жок");}
        return subCategoryRepo.findResponsesByCategoryId(categoryId);
    }


    @Override
    public Map<String, List<SubCategoryResponse>> getSubCategoriesGroupedByCategory() {
        List<SubCategoryResponse> allSubCategories = subCategoryRepo.getAllSubCategoryResponses();
        return allSubCategories.stream()
                .collect(Collectors.groupingBy(
                        SubCategoryResponse::categoryName,
                        TreeMap::new, Collectors.toList()));
    }


    @Override
    public SimpleResponse updateSubCategory(Long id, SubCategoryRequest request) {
        SubCategory subCategory = subCategoryRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Подкатегория табылган жок"));
        if (request.name() != null) {
            subCategory.setName(request.name());}
        if (request.categoryId() != null) {
            Category category = categoryRepo.findById(request.categoryId())
                    .orElseThrow(() -> new NoSuchElementException("Категория табылган жок"));
            subCategory.setCategory(category);}

        subCategoryRepo.save(subCategory);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Подкатегория жаңыртылды").build();
    }



    @Override
    public SimpleResponse deleteSubCategory(Long id) {
        if (!subCategoryRepo.existsById(id)) {
            throw new NoSuchElementException("Подкатегория с ID " + id + " не найдена");}
        subCategoryRepo.deleteById(id);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Подкатегория с ID " + id + " успешно удалена").build();
    }


}