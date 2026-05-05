package Drago.Drago_Med.Service;

import Drago.Drago_Med.Entity.guardian;
import Drago.Drago_Med.Entity.medList;
import Drago.Drago_Med.Repository.Guardian_Repository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
@Service
@RequiredArgsConstructor
public class Guardian_Services {
private final Guardian_Repository guardianRepository;
    public guardian addguardian(@RequestBody guardian record){
        System.out.println(record);

        return guardianRepository.save(record);
    }
    public guardian getguardian(){
        return guardianRepository.findTopByOrderByIdDesc();
    }
}
