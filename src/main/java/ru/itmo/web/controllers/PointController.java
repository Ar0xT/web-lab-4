package ru.itmo.web.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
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

    @GetMapping("/")
    public String main(@RequestParam(required = false) Double r, Model model) {
        model.addAttribute("results", resultStore.getAll());
        model.addAttribute("xValues", List.of("-2", "-1.5", "-1", "-0.5", "0", "0,5", "1", "1.5", "2"));
        return "main";
    }

    @GetMapping(value = "/check")
    public String check(@RequestParam List<Double> x, @RequestParam double y, @RequestParam double r) {
        List<String> lines = new ArrayList<>();
        for (double xCoord: x) {
            lines.add(pointService.check(xCoord, y, r).toString());
        }
        return String.join("\n", lines);
    }




    @GetMapping(value = "/stats")
    public String getStats() {
        List<Result> results = resultStore.getAll();
        int total = results.size();
        int hits = 0;
        LocalDateTime lastCleared = resultStore.getLastCleared();
        for (Result result: results) {
            if (result.isHit()) ++hits;
        }
        int misses = total - hits;
        return  "total=" + total + " " +
                "hits=" + hits + " " +
                "misses=" + misses + " " +
                "lastCleared=" + (lastCleared == null ? "never" : lastCleared.toString());
    }
}
