package Drago.Drago_Med.Service;

import Drago.Drago_Med.Entity.guardian;
import Drago.Drago_Med.Entity.medList;
import Drago.Drago_Med.Repository.Med_Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class Med_Service {
    @Autowired
    private Med_Repository med_repository;

    public medList addMed(@RequestBody medList record){
        System.out.println(record);

      return med_repository.save(record);
    }
    public List<medList> getMed(){


        return med_repository.findAll();
    }

}
