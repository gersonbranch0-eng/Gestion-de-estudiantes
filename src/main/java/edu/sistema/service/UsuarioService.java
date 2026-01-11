package edu.sistema.service;

import edu.sistema.model.Usuario;
import edu.sistema.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario autenticar(String correo, String contrasena) {
        return usuarioRepository.findByCorreo(correo)
                .filter(user -> user.getContrasena().equals(contrasena))
                .orElse(null);
    }
}