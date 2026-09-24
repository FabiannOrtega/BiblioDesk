package Service;
import Datos.AuthDAO;
import Model.Usuario;

public class AuthService {

    private final AuthDAO authDAO;

    public AuthService() {
        this.authDAO = new AuthDAO();
    }

    public Usuario iniciarSesion(String usuario, String contrasena) {

        if (usuario == null || usuario.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "El usuario es obligatorio."
            );
        }

        if (contrasena == null || contrasena.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "La contraseña es obligatoria."
            );
        }

        Usuario usuarioEncontrado = authDAO.login(
            usuario.trim(),
            contrasena
        );

        if (usuarioEncontrado == null) {
            throw new IllegalArgumentException(
                "Usuario o contraseña incorrectos."
            );
        }

        return usuarioEncontrado;
    }
}