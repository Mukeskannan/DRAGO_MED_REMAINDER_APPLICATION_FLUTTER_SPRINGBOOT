package Drago.Drago_Med.Controller;

import Drago.Drago_Med.Entity.guardian;
import Drago.Drago_Med.Entity.medList;
import Drago.Drago_Med.Service.Med_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Drago/Med")
public class Med_Controller {
    @Autowired
    private Med_Service med_service;

    @PostMapping("/Add_Med")
    ResponseEntity<?> Add_Med(@RequestBody medList record) {
        System.out.println(record);

        med_service.addMed(record);
        return ResponseEntity.status(HttpStatus.OK).body("Record Added Successfully");
    }

    @GetMapping("/get_Med")
    ResponseEntity<?> Get_Med() {

        return ResponseEntity.status(HttpStatus.OK).body(med_service.getMed());
    }
}