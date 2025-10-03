package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Entity
public class CustormerDetails {


    private String name;
    private String email;
    @Id
    private String phone;
    private String address;

}
