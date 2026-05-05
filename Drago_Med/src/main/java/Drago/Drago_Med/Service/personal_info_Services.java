package Drago.Drago_Med.Service;

import Drago.Drago_Med.Entity.personal_info;
import Drago.Drago_Med.Repository.Personal_info_Respository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class personal_info_Services {
    @Autowired
    private Personal_info_Respository personalInfoRespository;
    public void addPersonalInfo(personal_info record){
         personalInfoRespository.save(record);
    }

    public personal_info getPersonalInfo(){
        return personalInfoRespository.findTopByOrderByIdDesc();
    }
}
