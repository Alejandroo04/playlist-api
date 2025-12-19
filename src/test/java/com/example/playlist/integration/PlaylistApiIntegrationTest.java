package com.example.playlist.integration;

import com.example.playlist.dto.CancionDTO;
import com.example.playlist.dto.CreateListaRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class PlaylistApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(username = "user", password = "password", roles = "USER")
    void testFlujosCompleto_CrearObtenerEliminar() throws Exception {
        // 1. Crear una lista
        CancionDTO cancion = new CancionDTO();
        cancion.setTitulo("Bohemian Rhapsody");
        cancion.setArtista("Queen");
        cancion.setAlbum("A Night at the Opera");
        cancion.setAnno("1975");
        cancion.setGenero("Rock");

        CreateListaRequest request = new CreateListaRequest();
        request.setNombre("Test Lista");
        request.setDescripcion("Lista de prueba");
        request.setCanciones(Arrays.asList(cancion));

        mockMvc.perform(post("/lists")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("Test Lista"));

        // 2. Obtener todas las listas - debe contener la lista creada
        mockMvc.perform(get("/lists"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.nombre == 'Test Lista')]").exists());

        // 3. Obtener la lista por nombre
        mockMvc.perform(get("/lists/Test Lista"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Test Lista"))
                .andExpect(jsonPath("$.canciones[0].titulo").value("Bohemian Rhapsody"));

        // 4. Eliminar la lista
        mockMvc.perform(delete("/lists/Test Lista")
                .with(csrf()))
                .andExpect(status().isNoContent());

        // 5. Verificar que la lista ya no existe (404)
        mockMvc.perform(get("/lists/Test Lista"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(username = "user", password = "password", roles = "USER")
    void testCrearVariasListas_YObtenerlas() throws Exception {
        // Crear primera lista
        CreateListaRequest request1 = new CreateListaRequest();
        request1.setNombre("Rock Classics");
        request1.setDescripcion("Rock");
        request1.setCanciones(Arrays.asList());

        mockMvc.perform(post("/lists")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request1)))
                .andExpect(status().isCreated());

        // Crear segunda lista
        CreateListaRequest request2 = new CreateListaRequest();
        request2.setNombre("Pop Hits");
        request2.setDescripcion("Pop");
        request2.setCanciones(Arrays.asList());

        mockMvc.perform(post("/lists")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request2)))
                .andExpect(status().isCreated());

        // Obtener todas y verificar que hay al menos 2
        mockMvc.perform(get("/lists"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.nombre == 'Rock Classics')]").exists())
                .andExpect(jsonPath("$[?(@.nombre == 'Pop Hits')]").exists());
    }

    @Test
    @WithMockUser(username = "user", password = "password", roles = "USER")
    void testValidacion_NombreVacio_RetornaBadRequest() throws Exception {
        CreateListaRequest request = new CreateListaRequest();
        request.setNombre("");
        request.setDescripcion("Test");

        mockMvc.perform(post("/lists")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(username = "user", password = "password", roles = "USER")
    void testBuscarListaInexistente_Retorna404() throws Exception {
        mockMvc.perform(get("/lists/Lista Que No Existe"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    @WithMockUser(username = "user", password = "password", roles = "USER")
    void testEliminarListaInexistente_Retorna404() throws Exception {
        mockMvc.perform(delete("/lists/Lista Que No Existe")
                .with(csrf()))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());
    }
}
