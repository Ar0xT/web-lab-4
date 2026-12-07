package ru.itmo.web.service;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.ApplicationScope;
import ru.itmo.web.model.Result;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

// Poor man's database for lab4.
@Component
@ApplicationScope
public class ResultStore {
    private final List<Result> results = new CopyOnWriteArrayList<>();
    private volatile LocalDateTime lastCleared;

    public void add(Result result) {
        if (result != null) {
            results.add(result);
        }
    }

    public List<Result> getAll() {
        return List.copyOf(results);
    }

    public void clear() {
        results.clear();
        lastCleared = LocalDateTime.now();
    }

    public LocalDateTime getLastCleared() {
        return lastCleared;
    }
}
