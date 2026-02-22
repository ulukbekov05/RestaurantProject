package peaksoft.restaurantproject.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.category.CategoryRequest;
import peaksoft.restaurantproject.dto.category.CategoryResponse;
import peaksoft.restaurantproject.entity.Category;
import peaksoft.restaurantproject.repository.CategoryRepo;
import peaksoft.restaurantproject.service.CategoryService;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo;

    @Override
    public SimpleResponse save(CategoryRequest request) {
        Category category = new Category();
        category.setName(request.name());
        categoryRepo.save(category);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Category ийгиликтүү түзүлдү")
                .build();
    }

    @Override
    public List<CategoryResponse> findAll() {
        return categoryRepo.findAll()
                .stream()
                .map(c -> new CategoryResponse(c.getId(), c.getName())).toList();
    }

    @Override
    public CategoryResponse findById(Long id) {
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Category табылган жок"));
        return new CategoryResponse(category.getId(), category.getName());
    }

    @Override
    public SimpleResponse update(Long id, CategoryRequest request) {
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category табылган жок"));
        category.setName(request.name());
        categoryRepo.save(category);

        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Category ийгиликтүү жаңыртылды")
                .build();
    }

    @Override
    public SimpleResponse delete(Long id) {
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Category табылган жок"));
        categoryRepo.delete(category);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Category өчүрүлдү")
                .build();
    }
}
