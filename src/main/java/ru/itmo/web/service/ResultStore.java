package ru.itmo.web.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.itmo.web.model.Result;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class ResultStore {
    private final List<Result> results = new CopyOnWriteArrayList<>();
    private volatile LocalDateTime lastCleared;

    public ResultStore() {
        System.out.println("Creating resultSture");
    }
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
