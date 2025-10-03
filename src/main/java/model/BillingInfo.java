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
public class BillingInfo {

    @Id
    private String itemcode;
    private String date;
    private String description;
    private double price;
    private int qty;


}
