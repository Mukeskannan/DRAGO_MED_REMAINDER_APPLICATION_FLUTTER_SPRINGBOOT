
package Drago.Drago_Med.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;



@Entity
@Data
@Table(name = "Guardian_Details")
public class guardian {
    @GeneratedValue
    @Id
    private Long id;
    private String Name;
    private String Email;
    private String Relation;
    @JsonProperty("Phone")
    private String Phone_Number;
}
