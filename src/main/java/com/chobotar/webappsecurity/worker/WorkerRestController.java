package com.chobotar.webappsecurity.worker;


/*
    @author  User
    @project  Web-app-security
    @class  WorkerRestController
    @version  1.0.0
    @since  28.09.2025 - 00.20
*/

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/v1/workers")
@AllArgsConstructor
public class WorkerRestController {

    private final WorkerService service;

    @GetMapping
    public List<Worker> getWorkers() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Worker getOneWorker(@PathVariable String id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteWorker(@PathVariable String id) {
        service.deleteById(id);
    }

    @PostMapping
    public void createWorker(@RequestBody Worker worker) {
        service.create(worker);
    }

    @PutMapping("/{id}")
    public void updateWorker(@PathVariable String id, @RequestBody Worker worker) {
        service.update(id, worker);
    }

    @GetMapping("/hello/admin")
    public String helloAdmin() { return "Hello, admin!"; }

    @GetMapping("/hello/user")
    public String helloUser() { return "Hello, user!"; }

    @GetMapping("/hello/superadmin")
    public String helloSuperadmin() { return "Hello, superadmin!"; }
}
