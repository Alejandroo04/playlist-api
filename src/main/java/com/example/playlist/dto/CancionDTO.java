package com.example.playlist.dto;

import com.example.playlist.model.Cancion;

public class CancionDTO {

    private String titulo;
    private String artista;
    private String album;
    private String anno;
    private String genero;

    // Constructores
    public CancionDTO() {}

    public CancionDTO(String titulo, String artista, String album, String anno, String genero) {
        this.titulo = titulo;
        this.artista = artista;
        this.album = album;
        this.anno = anno;
        this.genero = genero;
    }

    // Constructor desde entidad
    public CancionDTO(Cancion cancion) {
        this.titulo = cancion.getTitulo();
        this.artista = cancion.getArtista();
        this.album = cancion.getAlbum();
        this.anno = cancion.getAnno();
        this.genero = cancion.getGenero();
    }

    // Método para convertir a entidad
    public Cancion toEntity() {
        return new Cancion(titulo, artista, album, anno, genero);
    }

    // Getters y Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getAnno() {
        return anno;
    }

    public void setAnno(String anno) {
        this.anno = anno;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}

