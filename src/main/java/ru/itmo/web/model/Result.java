package ru.itmo.web.model;

import java.time.LocalDateTime;

public class Result {
    private final double x;
    private final double y;
    private final double r;
    private boolean hit;
    private LocalDateTime checkedAt;

    public Result(double x, double y, double r, boolean hit, LocalDateTime checkedAt) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.hit = hit;
        this.checkedAt = checkedAt;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getR() {
        return r;
    }

    public boolean isHit() {
        return hit;
    }

    public LocalDateTime getCheckedAt() {
        return checkedAt;
    }

    @Override
    public String toString() {
        return "PointService{" +
                "x=" + x +
                ", y=" + y +
                ", r=" + r +
                ", hit=" + hit +
                ", checkedAt=" + checkedAt +
                '}';
    }
}
