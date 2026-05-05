package Drago.Drago_Med.Repository;

import Drago.Drago_Med.Entity.stocks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface Stock_Repository extends JpaRepository<stocks,Long> {
    Optional<stocks> findByName(String name);
}
