package peaksoft.restaurantproject.service;

import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.cheque.ChequeRequest;
import peaksoft.restaurantproject.dto.cheque.ChequeResponse;
import java.time.LocalDate;
import java.util.List;

public interface ChequeService {
    SimpleResponse create(ChequeRequest request);
    ChequeResponse getById(Long id);
    List<ChequeResponse> getAll();
    SimpleResponse update(Long id, ChequeRequest request);
    SimpleResponse delete(Long id);
    double getTotalForWaiterPerDay(Long waiterId, LocalDate date);
    double getAverageForRestaurantPerDay(Long restaurantId, LocalDate date);
}