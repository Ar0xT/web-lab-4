package ru.itmo.web.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import ru.itmo.web.model.Result;
import ru.itmo.web.service.PointService;
import ru.itmo.web.service.ResultStore;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
public class PointController {
    private final PointService pointService;
    private final ResultStore resultStore;

    public PointController(PointService pointService, ResultStore resultStore) {
        this.pointService = pointService;
        this.resultStore = resultStore;
    }

    @ResponseBody
    @GetMapping(value = "/check", produces = "text/plain;charset=UTF-8")
    public String check(@RequestParam List<Double> x, @RequestParam double y, @RequestParam double r) {
        List<String> lines = new ArrayList<>();
        for (double xCoord: x) {
            lines.add(pointService.check(xCoord, y, r).toString());
        }
        return String.join("\n", lines);
    }

    @GetMapping(value = "/results", produces = "text/plain;charset=UTF-8")
    @ResponseBody
    public String getResults() {
        StringBuilder sb = new StringBuilder();
        for (Result result: resultStore.getAll()) {
            sb.append(result.toString()).append("\n");
        }
        return sb.toString();
    }

    @GetMapping(value = "/stats", produces = "text/plain;charset=UTF-8")
    @ResponseBody
    public String getStats() {
        List<Result> results = resultStore.getAll();
        int total = results.size();
        int hits = 0;
        int misses = total - hits;
        LocalDateTime lastCleared = resultStore.getLastCleared();
        for (Result result: results) {
            if (result.isHit()) ++hits;
        }
        return  "total=" + total + " " +
                "hits=" + hits + " " +
                "misses=" + misses + " " +
                "lastCleared=" + (lastCleared == null ? "never" : lastCleared.toString());
    }
}
