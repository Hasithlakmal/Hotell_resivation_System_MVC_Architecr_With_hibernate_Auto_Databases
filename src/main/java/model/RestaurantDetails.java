package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Entity
public class RestaurantDetails {

    @Id
    private String itemcode;
    private int qty;
    private String description;
    private double price;
    private String date;


}
