package com.networkx;

import com.networkx.model.Usuario;
import com.networkx.repository.UsuarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.ui.Model;

/**
 * Controlador encargado de gestionar las operaciones CRUD
 * (Crear, Leer, Actualizar y Eliminar) de la entidad Usuario.
 * Se comunica con el repositorio y las vistas Thymeleaf.
 */
@Controller
public class UsuarioController {

    // Repositorio para acceder a la base de datos de usuarios
    private final UsuarioRepository usuarioRepository;

    // Constructor con inyección de dependencias
    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Mostrar el formulario para registrar un nuevo usuario.
     * @return vista usuario-form.html
     */
    @GetMapping("/usuarios/nuevo")
    public String mostrarFormulario() {
        return "usuario-form"; // busca usuario-form.html en /templates
    }

    /**
     * Guardar un nuevo usuario en la base de datos.
     * @param usuario objeto Usuario enviado desde el formulario
     * @return redirección al listado de usuarios
     */
    @PostMapping("/usuarios")
    public String guardarUsuario(Usuario usuario) {
        usuarioRepository.save(usuario);
        return "redirect:/usuarios"; // vuelve al listado después de guardar
    }

    /**
     * Listar todos los usuarios registrados.
     * @param model objeto Model para enviar datos a la vista
     * @return vista usuarios-lista.html
     */
    @GetMapping("/usuarios")
    public String listarUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioRepository.findAll());
        return "usuarios-lista"; // busca usuarios-lista.html en /templates
    }

    /**
     * Mostrar el formulario de edición con los datos existentes de un usuario.
     * @param id identificador del usuario a editar
     * @param model objeto Model para enviar datos a la vista
     * @return vista usuario-form.html con datos cargados
     */
    @GetMapping("/usuarios/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        model.addAttribute("usuario", usuario);
        return "usuario-form"; // reutilizamos el mismo formulario
    }

    /**
     * Guardar los cambios realizados en un usuario existente.
     * @param id identificador del usuario a actualizar
     * @param usuario objeto Usuario con datos modificados
     * @return redirección al listado de usuarios
     */
    @PostMapping("/usuarios/editar/{id}")
    public String actualizarUsuario(@PathVariable Long id, Usuario usuario) {
        usuario.setId(id); // aseguramos que se actualice el mismo registro
        usuarioRepository.save(usuario);
        return "redirect:/usuarios"; // vuelve al listado
    }

    /**
     * Eliminar un usuario por su ID.
     * @param id identificador del usuario a eliminar
     * @return redirección al listado de usuarios
     */
    @GetMapping("/usuarios/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id) {
        usuarioRepository.deleteById(id);
        return "redirect:/usuarios"; // vuelve al listado
    }
}