package Drago.Drago_Med.Controller;

import Drago.Drago_Med.Entity.MedicineLog;
import Drago.Drago_Med.Service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicine")
@CrossOrigin
public class MedicineController {

    @Autowired
    private MedicineService service;

    //  CREATE LOG (MAIN API)
    @PostMapping("/log")
    public MedicineLog createLog(@RequestBody MedicineLog log) {

        System.out.println("📥 RECEIVED API CALL");
        System.out.println(log);

        return service.saveLog(log);
    }

    //  GET ALL LOGS
    @GetMapping("/all")
    public List<MedicineLog> getAllLogs() {
        return service.getAll();
    }

    //  OPTIONAL CHECK MISSED
    @GetMapping("/check-missed")
    public String checkMissed() {
        service.markMissedIfNotResponded();
        return "Checked missed logs";
    }

    @PutMapping("/update/{id}")
    public MedicineLog updateStatus(
            @PathVariable
            Integer id,
            @RequestParam String status) {

        return service.updateStatus(id, status);
    }

    //  DELETE MEDICINE LOG
    @DeleteMapping("/delete/{id}")
    public String deleteLog(@PathVariable Integer id) {
        service.deleteLog(id);
        return "Deleted successfully";
    }
}