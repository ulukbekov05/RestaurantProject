package peaksoft.restaurantproject.dto.cheque;

import java.time.LocalDate;
import java.util.List;

public record ChequeResponse(
        Long id,
        String waiterFullName,
        List<String> items,
        double totalPrice,
        double servicePercent,
        double grandTotal,
        LocalDate createdAt
) {}
