package edu.sistema.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin/dashboard";
    }

    @GetMapping("/curso")
    public String mostrarCursosDocente() {
        return "admin/curso-admin";
    }

    @GetMapping("/alumno")
    public String mostrarAlumnosDocente() {
        return "admin/alumno-admin";
    }

    @GetMapping("/reporte")
    public String mostrarReportesDocente() {
        return "admin/reporte-admin";
    }

}
