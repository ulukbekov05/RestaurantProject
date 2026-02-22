package peaksoft.restaurantproject.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.stopList.StopListRequest;
import peaksoft.restaurantproject.dto.stopList.StopListResponse;
import peaksoft.restaurantproject.entity.Menuitem;
import peaksoft.restaurantproject.entity.StopList;
import peaksoft.restaurantproject.repository.MenuitemRepo;
import peaksoft.restaurantproject.repository.StopListRepo;
import peaksoft.restaurantproject.service.StopListService;


import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class StopListServiceImpl implements StopListService {

    private final StopListRepo stopListRepo;
    private final MenuitemRepo menuItemRepo;

    @Override
    public SimpleResponse create(StopListRequest request) {
        Menuitem menuItem = menuItemRepo.findById(request.menuItemId())
                .orElseThrow(() -> new NoSuchElementException("Тамак табылган жок"));

        if (stopListRepo.existsByMenuitemIdAndDate(request.menuItemId(), request.date())) {
            return SimpleResponse.builder()
                    .httpStatus(HttpStatus.CONFLICT)
                    .message("Бул тамак бул датада мурун эле StopList ке кошулган")
                    .build();
        }

        StopList stopList = new StopList();
        stopList.setReason(request.reason());
        stopList.setDate(request.date());
        stopList.setMenuitem(menuItem);
        stopListRepo.save(stopList);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("StopList ийгиликтүү түзүлдү")
                .build();
    }

    @Override
    public StopListResponse getById(Long id) {
        StopList stopList = stopListRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("StopList табылган жок"));
        return mapToResponse(stopList);
    }

    @Override
    public List<StopListResponse> getAll() {
        return stopListRepo.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SimpleResponse update(Long id, StopListRequest request) {
        StopList stopList = stopListRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("StopList табылган жок"));

        boolean isDateChanged = !stopList.getDate().equals(request.date());
        boolean isMenuItemChanged = !stopList.getMenuitem().getId().equals(request.menuItemId());

        if (isDateChanged || isMenuItemChanged) {
            if (stopListRepo.existsByMenuitemIdAndDate(request.menuItemId(), request.date())) {
                return SimpleResponse.builder()
                        .httpStatus(HttpStatus.CONFLICT)
                        .message("Бул тамак бул датада мурун эле StopListте бар").build();
            }
        }

        if (request.reason() != null) {
            stopList.setReason(request.reason());
        }
        if (request.date() != null) {
            stopList.setDate(request.date());
        }
        if (request.menuItemId() != null && isMenuItemChanged) {
            Menuitem menuItem = menuItemRepo.findById(request.menuItemId())
                    .orElseThrow(() -> new NoSuchElementException("Тамак табылган жок"));
            stopList.setMenuitem(menuItem);}

        stopListRepo.save(stopList);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("StopList жаңыртылды")
                .build();
    }

    @Override
    public SimpleResponse delete(Long id) {
        if (!stopListRepo.existsById(id)) {
            throw new NoSuchElementException("StopList табылган жок");
        }
        stopListRepo.deleteById(id);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("StopList өчүрүлдү")
                .build();
    }

    private StopListResponse mapToResponse(StopList stopList) {
        return new StopListResponse(
                stopList.getId(),
                stopList.getReason(),
                stopList.getDate(),
                stopList.getMenuitem().getName()
        );
    }
}