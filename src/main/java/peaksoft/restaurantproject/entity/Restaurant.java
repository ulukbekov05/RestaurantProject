package peaksoft.restaurantproject.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "restaurant")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Restaurant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;
    private String restType;
    private Integer numberOfEmployees;
    private String service;
    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL)
    private List<User> users;


        public int getCurrentEmployeeCount() {
            return users != null ? users.size() : 0;
        }
        public boolean hasVacancy() {
            return getCurrentEmployeeCount() < numberOfEmployees;
        }
        public int getAvailablePositions() {
            return numberOfEmployees - getCurrentEmployeeCount();
        }
}