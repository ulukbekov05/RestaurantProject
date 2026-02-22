package peaksoft.restaurantproject.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(name = "menuitem")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Menuitem {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "menuitem_gen")
    @SequenceGenerator(name = "menuitem_gen", sequenceName = "menuitem_seq", allocationSize = 1)
    Long id;
    @Column(nullable = false)
    String name;
    String image;
    @Column(nullable = false)
    int price;
    String description;
    Boolean isVegetarian;
    @ManyToOne
    SubCategory subcategory;
    @OneToMany(mappedBy = "menuitem")
    List<StopList> stopLists;
    @ManyToMany(mappedBy = "menuitemList")
    List<Cheque> cheques;
    @ManyToOne
    Restaurant restaurant;
}
