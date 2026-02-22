package peaksoft.restaurantproject.api;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.menuItem.MenuItemRequest;
import peaksoft.restaurantproject.dto.menuItem.MenuItemResponse;

import peaksoft.restaurantproject.service.MenuitemService;

import java.util.List;

@RestController
@RequestMapping("/api/menu-items")
@RequiredArgsConstructor
public class MenuitemApi {

    private final MenuitemService menuItemService;

    @PostMapping
    public SimpleResponse create(@RequestBody MenuItemRequest request) {
        return menuItemService.create(request);
    }

    @GetMapping
    public List<MenuItemResponse> getAll() {
        return menuItemService.getAll();
    }

    @GetMapping("/{id}")
    public MenuItemResponse getById(@PathVariable Long id) {
        return menuItemService.getById(id);
    }

    @GetMapping("/search")
    public List<MenuItemResponse> search(@RequestParam String keyword) {
        return menuItemService.search(keyword);
    }

    @GetMapping("/sort")
    public List<MenuItemResponse> sortByPrice(@RequestParam(defaultValue = "asc") String order) {
        return menuItemService.sortByPrice(order);
    }

    @GetMapping("/filter")
    public List<MenuItemResponse> filterByVegetarian(@RequestParam Boolean vegetarian) {
        return menuItemService.filterByVegetarian(vegetarian);
    }

    @PutMapping("/{id}")
    public SimpleResponse update(@PathVariable Long id, @RequestBody MenuItemRequest request) {
        return menuItemService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public SimpleResponse delete(@PathVariable Long id) {
        return menuItemService.delete(id);
    }


}