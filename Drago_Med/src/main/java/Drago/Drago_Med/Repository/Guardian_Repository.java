package Drago.Drago_Med.Repository;

import Drago.Drago_Med.Entity.guardian;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Guardian_Repository extends JpaRepository<guardian,Long> {
    guardian findTopByOrderByIdDesc();
}
