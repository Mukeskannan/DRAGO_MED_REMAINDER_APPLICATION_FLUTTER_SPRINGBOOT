package Drago.Drago_Med.Repository;

import Drago.Drago_Med.Entity.guardian;
import Drago.Drago_Med.Entity.medList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Med_Repository extends JpaRepository<medList,Long> {
}

