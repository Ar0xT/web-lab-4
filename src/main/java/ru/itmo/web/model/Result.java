package ru.itmo.web.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Result {
    private final double x;
    private final double y;
    private final double r;
    private final boolean hit;
    private final LocalDateTime checkedAt;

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

    // these give 0.0001 and 3. Instead of 1.0E-4 and 3.0.
    public String getXText() {
        return plain(x);
    }

    public String getYText() {
        return plain(y);
    }

    public String getRText() {
        return plain(r);
    }

    private static String plain(double value) {
        return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString();
    }

    @Override
    public String toString() {
        return "Result{" +
                "x=" + x +
                ", y=" + y +
                ", r=" + r +
                ", hit=" + hit +
                ", checkedAt=" + checkedAt +
                '}';
    }
}
