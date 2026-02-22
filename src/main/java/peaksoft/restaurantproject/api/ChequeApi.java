package peaksoft.restaurantproject.api;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.cheque.ChequeRequest;
import peaksoft.restaurantproject.dto.cheque.ChequeResponse;
import peaksoft.restaurantproject.service.ChequeService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/cheques")
@RequiredArgsConstructor
public class ChequeApi {

    private final ChequeService chequeService;

    @PostMapping
    public SimpleResponse create(@RequestBody ChequeRequest request) {
        return chequeService.create(request);
    }

    @GetMapping
    public List<ChequeResponse> getAll() {
        return chequeService.getAll();
    }

    @GetMapping("/{id}")
    public ChequeResponse getById(@PathVariable Long id) {
        return chequeService.getById(id);
    }

    @PutMapping("/{id}")
    public SimpleResponse update(@PathVariable Long id, @RequestBody ChequeRequest request) {
        return chequeService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public SimpleResponse delete(@PathVariable Long id) {
        return chequeService.delete(id);
    }

    @GetMapping("/waiter-total")
    public double getWaiterTotal(@RequestParam Long waiterId, @RequestParam LocalDate date) {
        return chequeService.getTotalForWaiterPerDay(waiterId, date);
    }

    @GetMapping("/restaurant-average")
    public double getRestaurantAverage(@RequestParam Long restaurantId, @RequestParam LocalDate date) {
        return chequeService.getAverageForRestaurantPerDay(restaurantId, date);
    }
}