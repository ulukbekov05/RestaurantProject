package peaksoft.restaurantproject.dto.menuItem;

public record MenuItemResponse(
        Long id,
        String name,
        int price,
        Boolean isVegetarian,
        String subCategoryName,
        String categoryName,
        String restaurantName
) {}