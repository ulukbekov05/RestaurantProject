package peaksoft.restaurantproject.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import peaksoft.restaurantproject.dto.SimpleResponse;
import peaksoft.restaurantproject.dto.cheque.ChequeRequest;
import peaksoft.restaurantproject.dto.cheque.ChequeResponse;
import peaksoft.restaurantproject.entity.Cheque;
import peaksoft.restaurantproject.entity.Menuitem;
import peaksoft.restaurantproject.entity.User;
import peaksoft.restaurantproject.enums.Role;
import peaksoft.restaurantproject.repository.ChequeRepo;
import peaksoft.restaurantproject.repository.MenuitemRepo;
import peaksoft.restaurantproject.repository.UserRepo;
import peaksoft.restaurantproject.service.ChequeService;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ChequeServiceImpl implements ChequeService {

    private final ChequeRepo chequeRepo;
    private final UserRepo userRepo;
    private final MenuitemRepo menuItemRepo;

    @Override
    public SimpleResponse create(ChequeRequest request) {
        User waiter = userRepo.findById(request.userId())
                .orElseThrow(() -> new NoSuchElementException("Официант табылган жок"));

        if (waiter.getRole() != Role.WHITER && waiter.getRole() != Role.ADMIN) {

            return SimpleResponse.builder()
                    .httpStatus(HttpStatus.FORBIDDEN)
                    .message("Чекти официант же админ гана түзө алат").build();}

        List<Menuitem> items = menuItemRepo.findAllById(request.menuItemIds());
        if (items.size() != request.menuItemIds().size()) {
            throw new NoSuchElementException("Кээ бир тамактар табылган жок");}

        int totalPrice = items.stream().mapToInt(Menuitem::getPrice).sum();
        Cheque cheque = new Cheque();
        cheque.setPriceAverage(totalPrice);
        cheque.setServicePercent(request.servicePercent());
        cheque.setCreatedAt(LocalDate.now());
        cheque.setMenuitemList(items);
        cheque.setUser(waiter);
        chequeRepo.save(cheque);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Чек ийгиликтүү түзүлдү").build();}

    @Override
    public ChequeResponse getById(Long id) {
        Cheque cheque = chequeRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Чек табылган жок"));
        return mapToResponse(cheque);
    }

    @Override
    public List<ChequeResponse> getAll() {
        return chequeRepo.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SimpleResponse update(Long id, ChequeRequest request) {
        Cheque cheque = chequeRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Чек табылган жок"));
        if (request.userId() != null && !cheque.getUser().getId().equals(request.userId())) {
            User newWaiter = userRepo.findById(request.userId())
                    .orElseThrow(() -> new NoSuchElementException("Официант табылган жок"));
            cheque.setUser(newWaiter);}

        if (request.menuItemIds() != null) {
            List<Menuitem> items = menuItemRepo.findAllById(request.menuItemIds());
            if (items.size() != request.menuItemIds().size()) {
                throw new NoSuchElementException("Кээ бир тамактар табылган жок");}
            cheque.setMenuitemList(items);
            int totalPrice = items.stream().mapToInt(Menuitem::getPrice).sum();
            cheque.setPriceAverage(totalPrice);}

        if (request.servicePercent() != 0) {
            cheque.setServicePercent(request.servicePercent());}

        chequeRepo.save(cheque);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Чек жаңыртылды")
                .build();
    }

    @Override
    public SimpleResponse delete(Long id) {
        if (!chequeRepo.existsById(id)) {
            throw new NoSuchElementException("Чек табылган жок");}
        chequeRepo.deleteById(id);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Чек өчүрүлдү").build();}

    @Override
    public double getTotalForWaiterPerDay(Long waiterId, LocalDate date) {
        userRepo.findById(waiterId)
                .orElseThrow(() -> new NoSuchElementException("Официант табылган жок"));
        List<Cheque> cheques = chequeRepo.findByWaiterIdAndDate(waiterId, date);
        return cheques.stream().mapToDouble(Cheque::getPriceAverage).sum();
    }

    @Override
    public double getAverageForRestaurantPerDay(Long restaurantId, LocalDate date) {
        List<Cheque> cheques = chequeRepo.findByRestaurantIdAndDate(restaurantId, date);
        if (cheques.isEmpty()) return 0;
        double sum = cheques.stream().mapToDouble(Cheque::getPriceAverage).sum();
        return sum / cheques.size();
    }


    private ChequeResponse mapToResponse(Cheque cheque) {
        double totalPrice = cheque.getPriceAverage();
        double grandTotal = totalPrice + (totalPrice * cheque.getServicePercent() / 100);
        return new ChequeResponse(
                cheque.getId(),
                cheque.getUser().getFirstName() + " " + cheque.getUser().getLastName(),
                cheque.getMenuitemList().stream().map(Menuitem::getName).collect(Collectors.toList()),
                totalPrice,
                cheque.getServicePercent(),
                grandTotal,
                cheque.getCreatedAt()
        );
    }
}