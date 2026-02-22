package peaksoft.restaurantproject.service;

import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.menuItem.MenuItemRequest;
import peaksoft.restaurantproject.dto.menuItem.MenuItemResponse;
import java.util.List;

public interface MenuitemService {
    SimpleResponse create(MenuItemRequest request);
    MenuItemResponse getById(Long id);
    List<MenuItemResponse> getAll();
    List<MenuItemResponse> search(String keyword);
    List<MenuItemResponse> sortByPrice(String order);
    List<MenuItemResponse> filterByVegetarian(Boolean isVegetarian);
    SimpleResponse update(Long id, MenuItemRequest request);
    SimpleResponse delete(Long id);
}