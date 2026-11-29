package ru.itmo.web.service;


import org.springframework.stereotype.Service;
import ru.itmo.web.model.AreaChecker;
import ru.itmo.web.model.Result;

import java.time.LocalDateTime;

@Service
public class PointService {
    private final AreaChecker areaChecker;
    private final ResultStore resultStore;


    public PointService(AreaChecker areaChecker, ResultStore resultStore) {
        this.areaChecker = areaChecker;
        this.resultStore = resultStore;
        System.out.println("Creating point service");
    }

    public Result check(double x, double y, double r) {
        boolean isHit = areaChecker.isHit(x, y, r);
        Result result = new Result(x, y, r, isHit, LocalDateTime.now());
        resultStore.add(result);
        return result;
    }

}
