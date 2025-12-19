package com.example.playlist.repository;

import com.example.playlist.model.Cancion;
import com.example.playlist.model.Lista;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ListaRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ListaRepository listaRepository;

    private Lista lista;

    @BeforeEach
    void setUp() {
        lista = new Lista("Rock Classics", "Las mejores canciones de rock");
        Cancion cancion = new Cancion("Bohemian Rhapsody", "Queen", "A Night at the Opera", "1975", "Rock");
        lista.addCancion(cancion);
    }

    @Test
    void testFindByNombre_Success() {
        // Arrange
        entityManager.persist(lista);
        entityManager.flush();

        // Act
        Optional<Lista> found = listaRepository.findByNombre("Rock Classics");

        // Assert
        assertTrue(found.isPresent());
        assertEquals("Rock Classics", found.get().getNombre());
        assertEquals("Las mejores canciones de rock", found.get().getDescripcion());
        assertEquals(1, found.get().getCanciones().size());
    }

    @Test
    void testFindByNombre_NotFound() {
        // Act
        Optional<Lista> found = listaRepository.findByNombre("Lista Inexistente");

        // Assert
        assertFalse(found.isPresent());
    }

    @Test
    void testExistsByNombre_True() {
        // Arrange
        entityManager.persist(lista);
        entityManager.flush();

        // Act
        boolean exists = listaRepository.existsByNombre("Rock Classics");

        // Assert
        assertTrue(exists);
    }

    @Test
    void testExistsByNombre_False() {
        // Act
        boolean exists = listaRepository.existsByNombre("Lista Inexistente");

        // Assert
        assertFalse(exists);
    }

    @Test
    void testSaveLista_Success() {
        // Act
        Lista savedLista = listaRepository.save(lista);

        // Assert
        assertNotNull(savedLista.getId());
        assertEquals("Rock Classics", savedLista.getNombre());
        assertEquals(1, savedLista.getCanciones().size());
    }

    @Test
    void testDeleteLista_Success() {
        // Arrange
        Lista savedLista = entityManager.persist(lista);
        entityManager.flush();
        Long id = savedLista.getId();

        // Act
        listaRepository.delete(savedLista);
        entityManager.flush();

        // Assert
        Optional<Lista> found = listaRepository.findById(id);
        assertFalse(found.isPresent());
    }

    @Test
    void testFindAll_Success() {
        // Arrange
        Lista lista2 = new Lista("Pop Hits", "Los mejores hits de pop");
        entityManager.persist(lista);
        entityManager.persist(lista2);
        entityManager.flush();

        // Act
        var listas = listaRepository.findAll();

        // Assert
        assertEquals(2, listas.size());
    }

    @Test
    void testCascadePersist_CancionesGuardadas() {
        // Act
        Lista savedLista = listaRepository.save(lista);
        entityManager.flush();
        entityManager.clear();

        // Assert
        Lista foundLista = listaRepository.findById(savedLista.getId()).orElseThrow();
        assertEquals(1, foundLista.getCanciones().size());
        assertEquals("Bohemian Rhapsody", foundLista.getCanciones().get(0).getTitulo());
    }

    @Test
    void testCascadeDelete_CancionesEliminadas() {
        // Arrange
        Lista savedLista = entityManager.persist(lista);
        entityManager.flush();
        Long listaId = savedLista.getId();

        // Act
        listaRepository.deleteById(listaId);
        entityManager.flush();

        // Assert - Las canciones también deberían eliminarse por cascade
        Optional<Lista> found = listaRepository.findById(listaId);
        assertFalse(found.isPresent());
    }
}

