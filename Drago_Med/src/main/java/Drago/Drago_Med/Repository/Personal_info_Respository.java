package Drago.Drago_Med.Repository;


import Drago.Drago_Med.Entity.personal_info;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Personal_info_Respository extends JpaRepository<personal_info,Long> {
    personal_info findTopByOrderByIdDesc();

}
