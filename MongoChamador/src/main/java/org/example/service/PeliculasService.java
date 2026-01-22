package org.example.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import org.example.model.Actores;
import org.example.model.Peliculas;
import org.example.repository.ActoresRepository;
import org.example.repository.PeliculasRepository;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class PeliculasService {


    private final ActoresRepository actoresRepository;
    private final PeliculasRepository peliculasRepository;
    private final ObjectMapper objectMapper;


    public PeliculasService(ActoresRepository actoresRepository, PeliculasRepository peliculasRepository,ObjectMapper objectMapper) {
        this.actoresRepository = actoresRepository;
        this.peliculasRepository = peliculasRepository;
        this.objectMapper = objectMapper;

    }

    public void crearPeliculas(Peliculas peliculas){
        peliculasRepository.save(peliculas);
    }

    public List<Peliculas> findAllPeliculas(){
       return peliculasRepository.findAll();
    }

    public void exportarJSON(){
        List<Peliculas> peliculas = findAllPeliculas();
        Gson gson = new Gson();

        try(  FileWriter fileWriter = new FileWriter("/home/dam/Documentos/AD/Tarea3ADMongoPostgres/MongoChamador/src/main/java/org/example/JSON/prueba.json")) {

            String json = gson.toJson(peliculas);
            fileWriter.write(json);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
