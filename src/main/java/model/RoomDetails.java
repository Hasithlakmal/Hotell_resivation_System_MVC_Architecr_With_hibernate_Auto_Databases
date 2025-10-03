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

public class RoomDetails {

    @Id
    private long roomNumber;
    private String roomType;
    private double pricePerNight;
    private String description;
    private String roomStatus;
}
