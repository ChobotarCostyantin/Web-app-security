package com.chobotar.webappsecurity.worker;


/*
    @author  User
    @project  Web-app-security
    @class  worker
    @version  1.0.0
    @since  28.09.2025 - 00.06
*/

import lombok.*;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;


@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Worker {

    @Id
    private String id;
    private String name;
    private Integer age;
    private String position;
    private Double salary;

    public Worker(String name, Integer age, String position, Double salary) {
        this.name = name;
        this.age = age;
        this.position = position;
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Worker worker = (Worker) o;
        return id.equals(worker.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
