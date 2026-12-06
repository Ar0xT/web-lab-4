package ru.itmo.web.controllers;


import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import ru.itmo.web.model.Result;
import ru.itmo.web.service.PointService;
import ru.itmo.web.service.ResultStore;

import java.time.LocalDateTime;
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
        model.addAttribute("xValues", List.of("-2", "-1.5", "-1", "-0.5", "0", "0.5", "1", "1.5", "2"));
        model.addAttribute("r", r);
        return "main";
    }

    @GetMapping("/check")
    public String check(@RequestParam List<Double> x,
                        @RequestParam double y,
                        @RequestParam double r) {
        if (x.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "x is required");
        }
        for (Double xCoord : x) {
            if (!(xCoord != null && xCoord >= -2 && xCoord <= 2 && Math.rint(xCoord * 2) == xCoord * 2)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "x must be one of -2, -1.5, ..., 2");
            }
        }
        if (!(y > -3 && y < 3)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "y must be in (-3; 3)");
        }
        if (!(r > 2 && r < 5)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "r must be in (2; 5)");
        }

        for (Double xCoord : x) {
            pointService.check(xCoord, y, r);
        }
        return "redirect:/?r=" + r;
    }

    @GetMapping(value = "/stats")
    public String stats(Model model) {
        List<Result> results = resultStore.getAll();
        int total = results.size();
        int hits = 0;
        for (Result result: results) {
            if (result.isHit()) hits++;
        }
        int misses = total - hits;
        LocalDateTime lastCleared = resultStore.getLastCleared();
        model.addAttribute("total", total);
        model.addAttribute("hits", hits);
        model.addAttribute("misses", misses);
        model.addAttribute("total", lastCleared);
        return "stats";
    }

    @PostMapping(value = "/clear")
    public String clear() {
        resultStore.clear();
        return "redirect:/stats";
    }
}
