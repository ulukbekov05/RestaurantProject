package peaksoft.restaurantproject.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
@Entity
@Table(name = "stop_list", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"menuitem_id", "date"})})
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StopList {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "stopList_gen")
    @SequenceGenerator(name = "stopList_gen", sequenceName = "stopList_seq", allocationSize = 1)
    Long id;
    String reason;
    LocalDate date;
    @ManyToOne
    @JoinColumn(name = "menuitem_id")
    Menuitem menuitem;

}
