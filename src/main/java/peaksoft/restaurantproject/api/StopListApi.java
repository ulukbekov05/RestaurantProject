package peaksoft.restaurantproject.api;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.stopList.StopListRequest;
import peaksoft.restaurantproject.dto.stopList.StopListResponse;
import peaksoft.restaurantproject.service.StopListService;

import java.util.List;

@RestController
@RequestMapping("/api/stop-lists")
@RequiredArgsConstructor
public class StopListApi {

    private final StopListService stopListService;

    @PostMapping
    public SimpleResponse create(@RequestBody StopListRequest request) {
        return stopListService.create(request);
    }

    @GetMapping
    public List<StopListResponse> getAll() {
        return stopListService.getAll();
    }

    @GetMapping("/{id}")
    public StopListResponse getById(@PathVariable Long id) {
        return stopListService.getById(id);
    }


    @PutMapping("/{id}")
    public SimpleResponse update(@PathVariable Long id, @RequestBody StopListRequest request) {
        return stopListService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public SimpleResponse delete(@PathVariable Long id) {
        return stopListService.delete(id);
    }
}