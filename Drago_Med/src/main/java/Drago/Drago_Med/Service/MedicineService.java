package Drago.Drago_Med.Service;

import Drago.Drago_Med.Entity.MedicineLog;
import Drago.Drago_Med.Repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MedicineService {

    @Autowired
    private MedicineRepository repo;

    public MedicineLog saveLog(MedicineLog log) {

        System.out.println("📥 Incoming Log:");
        System.out.println("Medicine: " + log.getMedicineName());
        System.out.println("Time: " + log.getScheduledTime());
        System.out.println("Taken: " + log.getTaken());

        if (log.getTaken() == null) {
            log.setStatus("PENDING");
        } else if (log.getTaken()) {
            log.setStatus("TAKEN");
        } else {
            log.setStatus("MISSED");
        }

        return repo.save(log);
    }

    public List<MedicineLog> getAll() {
        return repo.findAll();
    }

    public void markMissedIfNotResponded() {

        List<MedicineLog> pending = repo.findByStatus("PENDING");

        for (MedicineLog log : pending) {

            if (log.getScheduledTime() == null) continue;

            if (log.getScheduledTime()
                    .plusMinutes(10)
                    .isBefore(LocalDateTime.now())) {

                MedicineLog missed = new MedicineLog();

                missed.setMedicineName(log.getMedicineName());
                missed.setScheduledTime(log.getScheduledTime());
                missed.setTaken(false);
                missed.setStatus("MISSED");

                repo.save(missed);

                log.setStatus("PROCESSED"); // optional
                repo.save(log);
            }
        }
    }
    public MedicineLog updateStatus(
            Integer id, String status) {

        Optional<MedicineLog> optionalLog = repo.findById(id);

        if (optionalLog.isEmpty()) {
            throw new RuntimeException("Medicine Log not found with id: " + id);
        }

        MedicineLog log = optionalLog.get();

        log.setStatus(status);

        if ("TAKEN".equalsIgnoreCase(status)) {
            log.setTaken(true);
        } else if ("MISSED".equalsIgnoreCase(status)) {
            log.setTaken(false);
        }

        return repo.save(log);
    }

    public void deleteLog(Integer id) {

        if (!repo.existsById(id)) {
            throw new RuntimeException("Medicine Log not found with id: " + id);
        }

        repo.deleteById(id);

        System.out.println("🗑 Deleted log with id: " + id);
    }
}