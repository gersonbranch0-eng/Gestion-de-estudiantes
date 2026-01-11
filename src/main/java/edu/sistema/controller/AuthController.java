package edu.sistema.controller;

import edu.sistema.model.Usuario;
import edu.sistema.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/")
    public String mostrarLogin() {
        return "index";
    }

    @PostMapping("/login")
    public String login(@RequestParam String correo, @RequestParam String contrasena, Model model) {
        System.out.println(correo);
        System.out.println(contrasena);
        Usuario usuario = usuarioService.autenticar(correo, contrasena);

        if (usuario != null) {
            if (usuario.getRol().equals("DOCENTE")) {
                return "redirect:/docente/dashboard";
            } else if (usuario.getRol().equals("ADMIN")) {
                return "redirect:/admin/dashboard";
            }
        }

        model.addAttribute("error", "Credenciales incorrectas");
        return "index";
    }
}
