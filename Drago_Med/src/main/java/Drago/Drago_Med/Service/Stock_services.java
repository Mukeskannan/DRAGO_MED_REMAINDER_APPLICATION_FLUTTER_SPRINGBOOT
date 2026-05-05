package Drago.Drago_Med.Service;

import Drago.Drago_Med.Entity.stocks;
import Drago.Drago_Med.Repository.Stock_Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Stock_services {

    @Autowired
    private Stock_Repository repo;

    public stocks saveOrUpdate(stocks record) {

        Optional<stocks> existing = repo.findByName(record.getName());

        if (existing.isPresent()) {

            stocks stock = existing.get();

            int oldValue = Integer.parseInt(stock.getStock_Value());
            int newValue = Integer.parseInt(record.getStock_Value());

            int total = oldValue + newValue;

            stock.setStock_Value(String.valueOf(total));
            stock.setType(record.getType());

            return repo.save(stock);

        } else {
            return repo.save(record);
        }
    }

    public List<stocks> gedStocks() {
        return repo.findAll();
    }

    public void reduceStock(String name) {

        Optional<stocks> optional = repo.findByName(name);

        if (optional.isEmpty()) {
            throw new RuntimeException("Stock not found");
        }

        stocks stock = optional.get();

        int current = Integer.parseInt(stock.getStock_Value());

        if (current > 0) {
            current = current - 1;
        }

        stock.setStock_Value(String.valueOf(current));

        repo.save(stock);
    }
}