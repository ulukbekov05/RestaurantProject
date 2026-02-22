package peaksoft.restaurantproject.dto.menuItem;

public record MenuItemRequest(
        String name,
        String image,
        int price,
        String description,
        Boolean isVegetarian,
        Long subCategoryId,
        Long restaurantId
) {}
