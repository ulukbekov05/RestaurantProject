package peaksoft.restaurantproject.dto.stopList;

import java.time.LocalDate;

public record StopListRequest(
        String reason,
        LocalDate date,
        Long menuItemId
) {}