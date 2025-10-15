package com.aplazo.backend.challenge.repository;


import com.aplazo.backend.challenge.Model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {}