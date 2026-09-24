package Service;

import Datos.UsuarioDAO;
import Model.Usuario;
import java.util.List;

public class UsuarioService {

    private final UsuarioDAO usuarioDAO;

    public UsuarioService() {
        this.usuarioDAO = new UsuarioDAO();
    }

    public boolean registrarUsuario(Usuario usuario) {

        validarUsuario(usuario);

        if (usuarioDAO.buscar(usuario.getCedula()) != null) {
            throw new IllegalArgumentException(
              "Ya existe un usuario con esa cédula."
            );
        }

        return usuarioDAO.guardar(usuario);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioDAO.listar();
    }

    public List<Usuario> filtrarPorCedula(String cedula) {

        if (cedula == null || cedula.trim().isEmpty()) {
            return usuarioDAO.listar();
        }

        return usuarioDAO.filtrarPorCedula(cedula.trim());
    }

    public List<Usuario> filtrarPorNombre(String nombre) {

        if (nombre == null || nombre.trim().isEmpty()) {
            return usuarioDAO.listar();
        }

        return usuarioDAO.filtrarPorNombre(nombre.trim());
    }

    public Usuario buscarUsuario(String cedula) {

        if (cedula == null || cedula.trim().isEmpty()) {
            throw new IllegalArgumentException(
              "La cédula es obligatoria."
            );
        }

        Usuario usuario = usuarioDAO.buscar(cedula.trim());

        if (usuario == null) {
            throw new IllegalArgumentException(
              "No se encontró ningún usuario con la cédula: " + cedula
            );
        }

        return usuario;
    }

    public boolean actualizarUsuario(Usuario usuario) {

    if (usuario == null) {
        throw new IllegalArgumentException(
            "Los datos del usuario son inválidos."
        );
    }

    if (usuario.getCedula() == null
        || usuario.getCedula().trim().isEmpty()) {

        throw new IllegalArgumentException(
            "La cédula es obligatoria."
        );
    }

    if (usuario.getNombre() == null
        || usuario.getNombre().trim().isEmpty()) {

        throw new IllegalArgumentException(
            "El nombre es obligatorio."
        );
    }

    if (usuario.getUsuario() == null
        || usuario.getUsuario().trim().isEmpty()) {

        throw new IllegalArgumentException(
            "El usuario es obligatorio."
        );
    }

    if (usuarioDAO.buscar(usuario.getCedula()) == null) {
        throw new IllegalArgumentException(
            "El usuario no existe."
        );
    }

    return usuarioDAO.actualizar(usuario);
}
    public boolean eliminarUsuario(String cedula) {

        if (cedula == null || cedula.trim().isEmpty()) {
            throw new IllegalArgumentException(
              "La cédula es obligatoria."
            );
        }

        if (usuarioDAO.buscar(cedula.trim()) == null) {
            throw new IllegalArgumentException(
              "El usuario no existe."
            );
        }

        return usuarioDAO.eliminar(cedula.trim());
    }

    private void validarUsuario(Usuario usuario) {

        if (usuario == null) {
            throw new IllegalArgumentException(
              "Los datos del usuario son inválidos."
            );
        }

        if (usuario.getCedula() == null
          || usuario.getCedula().trim().isEmpty()) {

            throw new IllegalArgumentException(
              "La cédula es obligatoria."
            );
        }

        if (usuario.getNombre() == null
          || usuario.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException(
              "El nombre es obligatorio."
            );
        }

        if (usuario.getUsuario() == null
          || usuario.getUsuario().trim().isEmpty()) {

            throw new IllegalArgumentException(
              "El usuario es obligatorio."
            );
        }

        if (usuario.getContrasena() == null
          || usuario.getContrasena().length() < 4) {

            throw new IllegalArgumentException(
              "La contraseña debe tener al menos 4 caracteres."
            );
        }
    }
}
