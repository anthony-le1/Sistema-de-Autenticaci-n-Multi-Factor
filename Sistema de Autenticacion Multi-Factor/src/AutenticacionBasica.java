import java.util.ArrayList;
import java.util.List;

public class AutenticacionBasica implements Autenticable, Auditable {

    private String usuario;
    private String password;
    private boolean sesionActiva;
    private int intentosFallidos;
    private List<String> historial;

    public AutenticacionBasica(String usuario, String password) {
        this.usuario = usuario;
        this.password = password;
        this.sesionActiva = false;
        this.intentosFallidos = 0;
        this.historial = new ArrayList<>();
    }

    @Override
    public boolean autenticar(String usuario, String password) {

        // Si ya está bloqueado
        if (intentosFallidos >= 3) {
            System.out.println("CUENTA BLOQUEADA - Contacte al administrador");
            return false;
        }

        boolean correcto = this.usuario.equals(usuario) && this.password.equals(password);

        registrarIntento(usuario, correcto);

        if (correcto) {
            sesionActiva = true;
            intentosFallidos = 0;
            System.out.println("✓ Autenticación exitosa");
            return true;
        } else {
            intentosFallidos++;
            int restantes = 3 - intentosFallidos;

            System.out.println("Intento " + intentosFallidos
                    + ": ✗ Fallido - Intentos restantes: " + (restantes >= 0 ? restantes : 0));

            if (intentosFallidos >= 3) {
                System.out.println("CUENTA BLOQUEADA - Contacte al administrador");
            }

            return false;
        }
    }

    @Override
    public void cerrarSesion() {
        sesionActiva = false;
    }

    @Override
    public boolean sesionActiva() {
        return sesionActiva;
    }

    @Override
    public void registrarIntento(String usuario, boolean exitoso) {
        historial.add(exitoso ? "LOGIN EXITOSO" : "LOGIN FALLIDO");
    }

    @Override
    public List<String> obtenerHistorial(String usuario) {
        return historial;
    }
}


