package com.example.playlist.service;

import com.example.playlist.dto.CreateListaRequest;
import com.example.playlist.dto.ListaDTO;
import com.example.playlist.exception.ResourceNotFoundException;
import com.example.playlist.model.Cancion;
import com.example.playlist.model.Lista;
import com.example.playlist.repository.ListaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ListaService {

    private final ListaRepository listaRepository;

    @Autowired
    public ListaService(ListaRepository listaRepository) {
        this.listaRepository = listaRepository;
    }

    public ListaDTO crearLista(CreateListaRequest request) {
        if (request.getNombre() == null || request.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la lista no es válido (ej: null) debe devolver un error '400 Bad Request'");
        }

        Lista lista = new Lista(request.getNombre(), request.getDescripcion());

        if (request.getCanciones() != null) {
            request.getCanciones().forEach(cancionDTO -> {
                Cancion cancion = cancionDTO.toEntity();
                lista.addCancion(cancion);
            });
        }

        Lista savedLista = listaRepository.save(lista);
        return new ListaDTO(savedLista);
    }

    @Transactional(readOnly = true)
    public List<ListaDTO> obtenerTodasLasListas() {
        return listaRepository.findAll().stream()
                .map(ListaDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ListaDTO obtenerListaPorNombre(String nombre) {
        Lista lista = listaRepository.findByNombre(nombre)
                .orElseThrow(() -> new ResourceNotFoundException("Si la lista no existe, debe devolver un '404 Not Found'"));
        return new ListaDTO(lista);
    }

    public void eliminarLista(String nombre) {
        Lista lista = listaRepository.findByNombre(nombre)
                .orElseThrow(() -> new ResourceNotFoundException("Si la lista no existe debe devolver un '404 Not Found'"));
        listaRepository.delete(lista);
    }
}

