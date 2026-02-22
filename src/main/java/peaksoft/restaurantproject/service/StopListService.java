package peaksoft.restaurantproject.service;

import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.stopList.StopListRequest;
import peaksoft.restaurantproject.dto.stopList.StopListResponse;
import java.time.LocalDate;
import java.util.List;

public interface StopListService {
    SimpleResponse create(StopListRequest request);
    StopListResponse getById(Long id);
    List<StopListResponse> getAll();
    SimpleResponse update(Long id, StopListRequest request);
    SimpleResponse delete(Long id);
}