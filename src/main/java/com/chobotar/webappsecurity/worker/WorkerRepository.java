package com.chobotar.webappsecurity.worker;


/*
    @author  User
    @project  Web-app-security
    @class  WorkerRepository
    @version  1.0.0
    @since  28.09.2025 - 00.17
*/

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkerRepository extends MongoRepository<Worker, String> {
}
