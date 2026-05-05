package Drago.Drago_Med.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "Med_List")
public class medList {
    @GeneratedValue
    @Id
    private Long id;
    private String medicineName;
    private String dosage;
    private int timesPerDay;
    private String times;
    private String days;
}
