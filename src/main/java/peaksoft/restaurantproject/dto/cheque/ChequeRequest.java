package peaksoft.restaurantproject.dto.cheque;

import java.util.List;

public record ChequeRequest(
        Long userId,
        List<Long> menuItemIds,
        double servicePercent
) {}
