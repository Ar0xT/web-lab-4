package ru.itmo.web.model;

import org.springframework.stereotype.Component;

@Component
public class AreaChecker {
    public AreaChecker() {
        System.out.println("Creating area checker");
    }
    public boolean isHit(double x, double y, double r) {
        return (x >= 0 && y >= 0 && y <= r - 2 * x) ||
                (x <= 0 && y <= 0 && Math.pow(x, 2) + Math.pow(y, 2) <= Math.pow(r, 2)) ||
                (x >= 0 && y <= 0 && x <= r && y >= -r);
    }
}
