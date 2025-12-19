package com.example.playlist.dto;

import com.example.playlist.model.Lista;
import java.util.List;
import java.util.stream.Collectors;

public class ListaDTO {

    private Long id;
    private String nombre;
    private String descripcion;
    private List<CancionDTO> canciones;

    // Constructores
    public ListaDTO() {}

    public ListaDTO(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public ListaDTO(Lista lista) {
        this.id = lista.getId();
        this.nombre = lista.getNombre();
        this.descripcion = lista.getDescripcion();
        this.canciones = lista.getCanciones().stream()
                .map(CancionDTO::new)
                .collect(Collectors.toList());
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<CancionDTO> getCanciones() {
        return canciones;
    }

    public void setCanciones(List<CancionDTO> canciones) {
        this.canciones = canciones;
    }
}

