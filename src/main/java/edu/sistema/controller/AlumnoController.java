package edu.sistema.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import edu.sistema.model.Alumno;
import edu.sistema.repository.AlumnoRepository;

import java.util.List;

@RestController
@RequestMapping("/api/alumnos")
@CrossOrigin(origins = "*")
public class AlumnoController {

    @Autowired
    private AlumnoRepository alumnoRepo;

    @PostMapping
    public Alumno guardarAlumno(@RequestBody Alumno alumno) {
        return alumnoRepo.save(alumno);
    }

    @GetMapping
    public List<Alumno> listarAlumnos() {
        return alumnoRepo.findAll();
    }

}
