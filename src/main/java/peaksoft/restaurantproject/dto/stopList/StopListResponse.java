package peaksoft.restaurantproject.dto.stopList;

import java.time.LocalDate;

public record StopListResponse(
        Long id,
        String reason,
        LocalDate date,
        String menuItemName
) {}
