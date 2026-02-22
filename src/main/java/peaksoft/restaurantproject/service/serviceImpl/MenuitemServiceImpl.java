package peaksoft.restaurantproject.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.menuItem.MenuItemRequest;
import peaksoft.restaurantproject.dto.menuItem.MenuItemResponse;
import peaksoft.restaurantproject.entity.Menuitem;
import peaksoft.restaurantproject.entity.Restaurant;
import peaksoft.restaurantproject.entity.SubCategory;
import peaksoft.restaurantproject.repository.MenuitemRepo;
import peaksoft.restaurantproject.repository.RestaurantRepo;
import peaksoft.restaurantproject.repository.SubCategoryRepo;
import peaksoft.restaurantproject.service.MenuitemService;


import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MenuitemServiceImpl implements MenuitemService {

    private final MenuitemRepo menuItemRepo;
    private final SubCategoryRepo subCategoryRepo;
    private final RestaurantRepo restaurantRepo;

    @Override
    public SimpleResponse create(MenuItemRequest request) {
        if (request.price() < 0) {
            return SimpleResponse.builder()
                    .httpStatus(HttpStatus.BAD_REQUEST)
                    .message("Баасы терс сан болушу мүмкүн эмес").build();
        }
        SubCategory subCategory = subCategoryRepo.findById(request.subCategoryId())
                .orElseThrow(() -> new NoSuchElementException("Подкатегория табылган жок"));
        Restaurant restaurant = restaurantRepo.findById(request.restaurantId())
                .orElseThrow(() -> new NoSuchElementException("Ресторан табылган жок"));
        Menuitem menuItem = new Menuitem();
        menuItem.setName(request.name());
        menuItem.setImage(request.image());
        menuItem.setPrice(request.price());
        menuItem.setDescription(request.description());
        menuItem.setIsVegetarian(request.isVegetarian());
        menuItem.setSubcategory(subCategory);
        menuItem.setRestaurant(restaurant);

        menuItemRepo.save(menuItem);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Меню ийгиликтүү түзүлдү").build();
    }

    @Override
    public MenuItemResponse getById(Long id) {
        Menuitem menuItem = menuItemRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Меню табылган жок"));
        return mapToResponse(menuItem);
    }

    @Override
    public List<MenuItemResponse> getAll() {
        return menuItemRepo.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<MenuItemResponse> search(String keyword) {
        return menuItemRepo.globalSearch(keyword).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<MenuItemResponse> sortByPrice(String order) {
        List<Menuitem> items;
        if ("asc".equalsIgnoreCase(order)) {
            items = menuItemRepo.findAllByOrderByPriceAsc();
        } else {
            items = menuItemRepo.findAllByOrderByPriceDesc();
        }
        return items.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<MenuItemResponse> filterByVegetarian(Boolean isVegetarian) {
        return menuItemRepo.findByIsVegetarian(isVegetarian).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SimpleResponse update(Long id, MenuItemRequest request) {
        Menuitem menuItem = menuItemRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Меню табылган жок"));
        if (request.price() < 0) {
            return SimpleResponse.builder()
                    .httpStatus(HttpStatus.BAD_REQUEST)
                    .message("Баасы терс сан болушу мүмкүн эмес").build();}
        if (request.name() != null) menuItem.setName(request.name());
        if (request.image() != null) menuItem.setImage(request.image());
        if (request.price() != 0) menuItem.setPrice(request.price());
        if (request.description() != null) menuItem.setDescription(request.description());
        if (request.isVegetarian() != null) menuItem.setIsVegetarian(request.isVegetarian());

        if (request.subCategoryId() != null) {
            SubCategory subCategory = subCategoryRepo.findById(request.subCategoryId())
                    .orElseThrow(() -> new NoSuchElementException("Подкатегория табылган жок"));
            menuItem.setSubcategory(subCategory);}
        if (request.restaurantId() != null) {
            Restaurant restaurant = restaurantRepo.findById(request.restaurantId())
                    .orElseThrow(() -> new NoSuchElementException("Ресторан табылган жок"));
            menuItem.setRestaurant(restaurant);}

        menuItemRepo.save(menuItem);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Меню жаңыртылды").build();
    }

    @Override
    public SimpleResponse delete(Long id) {
        if (!menuItemRepo.existsById(id)) {
            throw new NoSuchElementException("Меню табылган жок");}
        menuItemRepo.deleteById(id);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Меню өчүрүлдү").build();
    }


    private MenuItemResponse mapToResponse(Menuitem menuItem) {
        return new MenuItemResponse(
                menuItem.getId(),
                menuItem.getName(),
                menuItem.getPrice(),
                menuItem.getIsVegetarian(),
                menuItem.getSubcategory().getName(),
                menuItem.getSubcategory().getCategory().getName(),
                menuItem.getRestaurant().getName()
        );
    }
}