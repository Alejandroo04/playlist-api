package com.example.playlist.repository;

import com.example.playlist.model.Lista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ListaRepository extends JpaRepository<Lista, Long> {

    Optional<Lista> findByNombre(String nombre);

    boolean existsByNombre(String nombre);
}

