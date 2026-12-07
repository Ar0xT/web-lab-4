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

import java.util.LinkedHashSet;
import java.util.List;
import java.util.regex.Pattern;

@Controller
public class PointController {
    private static final Pattern NUMBER = Pattern.compile("-?\\d+(\\.\\d{1,10})?");
    private static final List<String> X_VALUES = List.of("-2", "-1.5", "-1", "-0.5", "0", "0.5", "1", "1.5", "2");

    private final PointService pointService;
    private final ResultStore resultStore;

    public PointController(PointService pointService, ResultStore resultStore) {
        this.pointService = pointService;
        this.resultStore = resultStore;
    }

    @GetMapping("/")
    public String main(@RequestParam(required = false) String r, Model model) {
        model.addAttribute("results", resultStore.getAll());
        model.addAttribute("xValues", X_VALUES);
        model.addAttribute("r", r);
        return "main";
    }

    @GetMapping("/check")
    public String check(@RequestParam List<Double> x,
                        @RequestParam String y,
                        @RequestParam String r) {
        if (x.isEmpty()) {
            throw badRequest("x is required");
        }
        for (Double xValue : x) {
            if (!(xValue != null && xValue >= -2 && xValue <= 2 && Math.round(xValue * 2) == xValue * 2)) {
                throw badRequest("x must be one of -2, -1.5, -1, -0.5, 0, 0.5, 1, 1.5, 2");
            }
        }
        double yValue = parseLimited(y, "y");
        if (!(yValue > -3 && yValue < 3)) {
            throw badRequest("y must be greater than -3 and less than 3");
        }
        double rValue = parseLimited(r, "r");
        if (!(rValue > 2 && rValue < 5)) {
            throw badRequest("r must be greater than 2 and less than 5");
        }

        for (Double xValue : new LinkedHashSet<>(x)) {
            pointService.check(xValue, yValue, rValue);
        }
        return "redirect:/?r=" + r;
    }

    @GetMapping("/click")
    public String click(@RequestParam String x,
                        @RequestParam String y,
                        @RequestParam String r) {
        double xValue = parseLimited(x, "x");
        double yValue = parseLimited(y, "y");
        double rValue = parseLimited(r, "r");
        if (!(xValue >= -6 && xValue <= 6)) {
            throw badRequest("x must be between -6 and 6");
        }
        if (!(yValue >= -6 && yValue <= 6)) {
            throw badRequest("y must be between -6 and 6");
        }
        if (!(rValue > 2 && rValue < 5)) {
            throw badRequest("r must be greater than 2 and less than 5");
        }
        pointService.check(xValue, yValue, rValue);
        return "redirect:/?r=" + r;
    }

    @GetMapping("/stats")
    public String stats(Model model) {
        List<Result> results = resultStore.getAll();
        int total = results.size();
        int hits = 0;
        for (Result result : results) {
            if (result.isHit()) {
                hits++;
            }
        }
        model.addAttribute("total", total);
        model.addAttribute("hits", hits);
        model.addAttribute("misses", total - hits);
        model.addAttribute("lastCleared", resultStore.getLastCleared());
        return "stats";
    }

    @PostMapping("/clear")
    public String clear() {
        resultStore.clear();
        return "redirect:/stats";
    }

    private static double parseLimited(String text, String name) {
        if (!NUMBER.matcher(text).matches()) {
            throw badRequest(name + " must be a number like 1.5, with at most 10 decimal places");
        }
        return Double.parseDouble(text);
    }

    private static ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
