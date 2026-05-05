package Drago.Drago_Med.Controller;

import Drago.Drago_Med.Entity.guardian;
import Drago.Drago_Med.Service.Guardian_Services;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Drago/Med")
@RequiredArgsConstructor
public class Guardian_Controller {
private final Guardian_Services guardianServices;
    @PostMapping("/add_guardian")
    ResponseEntity<?> Add_Guardian(@RequestBody guardian record){
        System.out.println("Called");
        System.out.println(record);

        guardianServices.addguardian(record);
        return ResponseEntity.status(HttpStatus.OK).body("Record Added Successfully");
    }
    @GetMapping("/get_guardian")
    ResponseEntity<?> Get_Guardian(){
        return ResponseEntity.status(HttpStatus.OK).body(guardianServices.getguardian());
    }
}


