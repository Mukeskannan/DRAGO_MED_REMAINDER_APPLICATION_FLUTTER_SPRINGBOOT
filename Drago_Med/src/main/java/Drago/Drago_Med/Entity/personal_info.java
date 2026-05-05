package Drago.Drago_Med.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Personal_Info")
public class personal_info {
    @GeneratedValue
    @Id
    private Long id;
    private String Name;
    private String Age;
    private String Phone_Number;
    private String Email;
    private String Gender;
    private String Med_Condition;
    private String Allergies;
}
