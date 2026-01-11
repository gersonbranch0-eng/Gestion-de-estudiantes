package edu.sistema.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/docente")
public class DocenteController {

    @GetMapping("/dashboard")
    public String dashboard() {
        return "docente/dashboard";
    }

    @GetMapping("/curso")
    public String mostrarCursosDocente() {
        return "docente/curso-docente";
    }

    @GetMapping("/alumno")
    public String mostrarAlumnosDocente() {
        return "docente/alumno-docente";
    }

    @GetMapping("/reporte")
    public String mostrarReportesDocente() {
        return "docente/reporte-docente";
    }

}
