package Drago.Drago_Med.Controller;

import Drago.Drago_Med.Entity.stocks;
import Drago.Drago_Med.Service.Stock_services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Drago/Med/")
public class Stock_Controller {
    @Autowired Stock_services stockServices;

    @PostMapping("/save_stock")
    ResponseEntity<?> saveStock(@RequestBody stocks record){

        System.out.println("RECEIVED: " + record);

        stocks saved = stockServices.saveOrUpdate(record);

        return ResponseEntity.ok(saved);
    }

    @GetMapping("/get_stock")
    ResponseEntity<?>getStocks(){
        return ResponseEntity.status(HttpStatus.OK).body(stockServices.gedStocks());
    }

    @PutMapping("/reduce-stock/{name}")
    public String reduceStock(@PathVariable String name) {
        stockServices.reduceStock(name);
        return "Stock reduced";
    }
}
