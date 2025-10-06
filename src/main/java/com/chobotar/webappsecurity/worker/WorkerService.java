package com.chobotar.webappsecurity.worker;


/*
    @author  User
    @project  Web-app-security
    @class  WorkerService
    @version  1.0.0
    @since  28.09.2025 - 00.19
*/

import jakarta.annotation.PostConstruct;
import lombok.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class WorkerService {

    private final WorkerRepository repository;

    private List<Worker> workers;

    @PostConstruct
    void init() {
        workers.add(new Worker("1", "John", 30, "Manager", 1000.0));
        workers.add(new Worker("2", "Jane", 25, "Developer", 800.0));
        workers.add(new Worker("3", "Bob", 40, "Designer", 1200.0));
        repository.deleteAll();
        repository.saveAll(workers);
    }

    public List<Worker> getAll() {
        return repository.findAll();
    }

    public Worker getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public void create(Worker worker) {
        repository.save(worker);
    }

    public void update(String id, Worker worker) {
        repository.findById(id).ifPresent(w -> {
            w.setName(worker.getName());
            w.setAge(worker.getAge());
            w.setPosition(worker.getPosition());
            w.setSalary(worker.getSalary());
            repository.save(w);
        });
    }
}
