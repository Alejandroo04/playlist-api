package com.example.playlist.controller;

import com.example.playlist.dto.CreateListaRequest;
import com.example.playlist.dto.ListaDTO;
import com.example.playlist.service.ListaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/lists")
public class ListaController {

    private final ListaService listaService;

    @Autowired
    public ListaController(ListaService listaService) {
        this.listaService = listaService;
    }

    /**
     * POST /lists - Añadir una nueva lista de reproducción
     * Si se añade satisfactoriamente, devuelve "201 Created" con la referencia a la URI
     * y el contenido de la lista.
     */
    @PostMapping
    public ResponseEntity<ListaDTO> crearLista(@Valid @RequestBody CreateListaRequest request) {
        ListaDTO listaDTO = listaService.crearLista(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{nombre}")
                .buildAndExpand(listaDTO.getNombre())
                .toUri();

        return ResponseEntity.created(location).body(listaDTO);
    }

    /**
     * GET /lists - Ver todas las listas de reproducción existentes
     */
    @GetMapping
    public ResponseEntity<List<ListaDTO>> obtenerTodasLasListas() {
        List<ListaDTO> listas = listaService.obtenerTodasLasListas();
        return ResponseEntity.ok(listas);
    }

    /**
     * GET /lists/{listName} - Ver descripción de una lista de reproducción seleccionada
     * Si la lista no existe, debe devolver un "404 Not Found"
     */
    @GetMapping("/{listName}")
    public ResponseEntity<ListaDTO> obtenerListaPorNombre(@PathVariable String listName) {
        ListaDTO listaDTO = listaService.obtenerListaPorNombre(listName);
        return ResponseEntity.ok(listaDTO);
    }

    /**
     * DELETE /lists/{listName} - Borrar una lista de reproducción
     * Si se realiza correctamente, debe devolver un "204 No Content"
     * Si la lista no existe debe devolver un "404 Not Found"
     */
    @DeleteMapping("/{listName}")
    public ResponseEntity<Void> eliminarLista(@PathVariable String listName) {
        listaService.eliminarLista(listName);
        return ResponseEntity.noContent().build();
    }
}

