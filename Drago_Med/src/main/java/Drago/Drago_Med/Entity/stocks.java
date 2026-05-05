package Drago.Drago_Med.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class stocks {
    @GeneratedValue
    @Id
    private Long id;
    private String name;
    private String stock_Value;
    private String type;
}
