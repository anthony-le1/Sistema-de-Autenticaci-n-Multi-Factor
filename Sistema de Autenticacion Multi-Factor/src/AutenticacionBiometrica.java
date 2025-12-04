import java.util.ArrayList;
import java.util.List;

public class AutenticacionBiometrica implements Autenticable, Auditable {

    private String usuario;
    private String huellaRegistrada;
    private String rostroRegistrado;
    private boolean sesionActiva;
    private List<String> historial;

    public AutenticacionBiometrica(String usuario, String huella, String rostro) {
        this.usuario = usuario;
        this.huellaRegistrada = huella;
        this.rostroRegistrado = rostro;
        this.historial = new ArrayList<>();
    }

    @Override
    public boolean autenticar(String usuario, String credencial) {
        System.out.println("Escaneando huella dactilar...");

        boolean coincide = huellaRegistrada.equals(credencial);

        if (coincide) {
            System.out.println("✓ Huella verificada - Confianza: ALTA");
            registrarIntento(usuario, true);
            sesionActiva = true;
            return true;
        }

        System.out.println("✗ Huella no coincide");
        registrarIntento(usuario, false);
        return false;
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
        historial.add(exitoso ? "Biométrico ALTO" : "Biométrico FALLIDO");
    }

    @Override
    public List<String> obtenerHistorial(String usuario) {
        return historial;
    }
}
