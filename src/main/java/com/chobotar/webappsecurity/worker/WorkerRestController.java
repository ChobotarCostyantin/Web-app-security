package com.chobotar.webappsecurity.worker;


/*
    @author  User
    @project  Web-app-security
    @class  WorkerRestController
    @version  1.0.0
    @since  28.09.2025 - 00.20
*/

import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/workers")
@AllArgsConstructor
public class WorkerRestController {

    private final WorkerService service;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN', 'SUPERADMIN')")
    public List<Worker> getWorkers() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN', 'SUPERADMIN')")
    public Worker getOneWorker(@PathVariable String id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SUPERADMIN')")
    public void deleteWorker(@PathVariable String id) {
        service.deleteById(id);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERADMIN')")
    public void createWorker(@RequestBody Worker worker) {
        service.create(worker);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERADMIN')")
    public void updateWorker(@PathVariable String id, @RequestBody Worker worker) {
        service.update(id, worker);
    }

    @GetMapping("/hello/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String helloAdmin() {
        return "Hello, admin!";
    }

    @GetMapping("/hello/user")
    @PreAuthorize("hasRole('USER')")
    public String helloUser() {
        return "Hello, user!";
    }

    @GetMapping("/hello/superadmin")
    @PreAuthorize("hasRole('SUPERADMIN')")
    public String helloSuperadmin() {
        return "Hello, superadmin!";
    }

    @GetMapping("/hello/stranger")
    public String helloStranger() {
        return "Hello, stranger!";
    }
}
