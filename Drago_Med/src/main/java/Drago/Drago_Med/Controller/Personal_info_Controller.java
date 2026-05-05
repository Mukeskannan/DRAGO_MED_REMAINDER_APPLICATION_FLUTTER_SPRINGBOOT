package Drago.Drago_Med.Controller;

import Drago.Drago_Med.Entity.personal_info;
import Drago.Drago_Med.Service.personal_info_Services;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Drago/Med")
@RequiredArgsConstructor
public class Personal_info_Controller {
    private final personal_info_Services personalInfoServices;
    @PostMapping("/Add_Personal_Info")
    ResponseEntity<?>Add_Personal_Info(@RequestBody personal_info record){

        personalInfoServices.addPersonalInfo(record);
        return ResponseEntity.status(HttpStatus.OK).body("Success");
    }

    @GetMapping("/get_Personal_Info")
    ResponseEntity<?>get_Personal_Info(){
        return ResponseEntity.status(HttpStatus.OK).body(personalInfoServices.getPersonalInfo());
    }
}
