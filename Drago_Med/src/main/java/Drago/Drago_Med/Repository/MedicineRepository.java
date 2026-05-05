package Drago.Drago_Med.Repository;

import Drago.Drago_Med.Entity.MedicineLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedicineRepository extends JpaRepository<MedicineLog, Integer> {

    List<MedicineLog> findByStatus(String status);
}