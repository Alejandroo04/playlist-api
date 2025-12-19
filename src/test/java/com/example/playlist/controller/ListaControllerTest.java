package com.example.playlist.controller;

import com.example.playlist.dto.CancionDTO;
import com.example.playlist.dto.CreateListaRequest;
import com.example.playlist.dto.ListaDTO;
import com.example.playlist.exception.ResourceNotFoundException;
import com.example.playlist.service.ListaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ListaController.class)
class ListaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ListaService listaService;

    @Autowired
    private ObjectMapper objectMapper;

    private CreateListaRequest validRequest;
    private ListaDTO listaDTO;
    private CancionDTO cancionDTO;

    @BeforeEach
    void setUp() {
        cancionDTO = new CancionDTO();
        cancionDTO.setTitulo("Bohemian Rhapsody");
        cancionDTO.setArtista("Queen");
        cancionDTO.setAlbum("A Night at the Opera");
        cancionDTO.setAnno("1975");
        cancionDTO.setGenero("Rock");

        validRequest = new CreateListaRequest();
        validRequest.setNombre("Rock Classics");
        validRequest.setDescripcion("Las mejores canciones de rock");
        validRequest.setCanciones(Arrays.asList(cancionDTO));

        listaDTO = new ListaDTO();
        listaDTO.setId(1L);
        listaDTO.setNombre("Rock Classics");
        listaDTO.setDescripcion("Las mejores canciones de rock");
        listaDTO.setCanciones(Arrays.asList(cancionDTO));
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    void testCrearLista_Success() throws Exception {
        // Arrange
        when(listaService.crearLista(any(CreateListaRequest.class))).thenReturn(listaDTO);

        // Act & Assert
        mockMvc.perform(post("/lists")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validRequest)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(header().string("Location", "http://localhost/lists/Rock%20Classics"))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Rock Classics"))
                .andExpect(jsonPath("$.descripcion").value("Las mejores canciones de rock"))
                .andExpect(jsonPath("$.canciones[0].titulo").value("Bohemian Rhapsody"));

        verify(listaService, times(1)).crearLista(any(CreateListaRequest.class));
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    void testCrearLista_NombreVacio_ReturnsBadRequest() throws Exception {
        // Arrange
        validRequest.setNombre("");

        // Act & Assert
        mockMvc.perform(post("/lists")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.nombre").value("El nombre es obligatorio"));
    }

    @Test
    void testCrearLista_SinAutenticacion_ReturnsForbidden() throws Exception {
        // Act & Assert
        mockMvc.perform(post("/lists")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validRequest)))
                .andExpect(status().isForbidden());

        verify(listaService, never()).crearLista(any(CreateListaRequest.class));
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    void testObtenerTodasLasListas_Success() throws Exception {
        // Arrange
        ListaDTO lista2 = new ListaDTO();
        lista2.setId(2L);
        lista2.setNombre("Pop Hits");
        lista2.setDescripcion("Los mejores hits de pop");
        lista2.setCanciones(Collections.emptyList());

        when(listaService.obtenerTodasLasListas()).thenReturn(Arrays.asList(listaDTO, lista2));

        // Act & Assert
        mockMvc.perform(get("/lists"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nombre").value("Rock Classics"))
                .andExpect(jsonPath("$[1].nombre").value("Pop Hits"));

        verify(listaService, times(1)).obtenerTodasLasListas();
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    void testObtenerTodasLasListas_ListaVacia() throws Exception {
        // Arrange
        when(listaService.obtenerTodasLasListas()).thenReturn(Collections.emptyList());

        // Act & Assert
        mockMvc.perform(get("/lists"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));

        verify(listaService, times(1)).obtenerTodasLasListas();
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    void testObtenerListaPorNombre_Success() throws Exception {
        // Arrange
        when(listaService.obtenerListaPorNombre("Rock Classics")).thenReturn(listaDTO);

        // Act & Assert
        mockMvc.perform(get("/lists/{listName}", "Rock Classics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Rock Classics"))
                .andExpect(jsonPath("$.descripcion").value("Las mejores canciones de rock"))
                .andExpect(jsonPath("$.canciones[0].titulo").value("Bohemian Rhapsody"));

        verify(listaService, times(1)).obtenerListaPorNombre("Rock Classics");
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    void testObtenerListaPorNombre_NotFound() throws Exception {
        // Arrange
        when(listaService.obtenerListaPorNombre("Lista Inexistente"))
                .thenThrow(new ResourceNotFoundException("Si la lista no existe, debe devolver un '404 Not Found'"));

        // Act & Assert
        mockMvc.perform(get("/lists/{listName}", "Lista Inexistente"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());

        verify(listaService, times(1)).obtenerListaPorNombre("Lista Inexistente");
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    void testEliminarLista_Success() throws Exception {
        // Arrange
        doNothing().when(listaService).eliminarLista("Rock Classics");

        // Act & Assert
        mockMvc.perform(delete("/lists/{listName}", "Rock Classics")
                .with(csrf()))
                .andExpect(status().isNoContent());

        verify(listaService, times(1)).eliminarLista("Rock Classics");
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    void testEliminarLista_NotFound() throws Exception {
        // Arrange
        doThrow(new ResourceNotFoundException("Si la lista no existe debe devolver un '404 Not Found'"))
                .when(listaService).eliminarLista("Lista Inexistente");

        // Act & Assert
        mockMvc.perform(delete("/lists/{listName}", "Lista Inexistente")
                .with(csrf()))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());

        verify(listaService, times(1)).eliminarLista("Lista Inexistente");
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    void testCrearLista_ConNombreConEspacios() throws Exception {
        // Arrange
        validRequest.setNombre("Mi Lista Favorita");
        listaDTO.setNombre("Mi Lista Favorita");
        when(listaService.crearLista(any(CreateListaRequest.class))).thenReturn(listaDTO);

        // Act & Assert
        mockMvc.perform(post("/lists")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("Mi Lista Favorita"));
    }
}
