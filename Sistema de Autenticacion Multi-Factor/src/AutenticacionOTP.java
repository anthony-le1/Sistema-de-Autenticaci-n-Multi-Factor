import java.util.ArrayList;
import java.util.List;

public class AutenticacionOTP implements Autenticable, MultiFactor, Auditable {

    private String usuario;
    private String password;
    private String codigoOTP;
    private int intentos;
    private boolean sesionActiva;
    private List<String> historial;

    public AutenticacionOTP(String usuario, String password) {
        this.usuario = usuario;
        this.password = password;
        this.historial = new ArrayList<>();
        this.sesionActiva = false;
        this.intentos = 3;
    }

    @Override
    public String generarCodigoVerificacion() {
        codigoOTP = String.format("%06d", (int)(Math.random() * 1_000_000));
        intentos = 3;

        System.out.println("Código OTP generado: " + codigoOTP);
        System.out.println("Código enviado por SMS");

        return codigoOTP;
    }

    @Override
    public boolean verificarCodigo(String codigo) {
        if (intentos <= 0) {
            System.out.println("✗ Sin intentos restantes");
            return false;
        }

        intentos--;

        if (codigoOTP.equals(codigo)) {
            System.out.println("✓ Código verificado correctamente");
            return true;
        } else {
            System.out.println("✗ Código incorrecto - Intentos restantes: " + intentos);
            return false;
        }
    }

    @Override
    public int intentosRestantes() {
        return intentos;
    }

    @Override
    public boolean autenticar(String usuario, String password) {
        boolean correcto = this.usuario.equals(usuario) && this.password.equals(password);
        registrarIntento(usuario, correcto);

        if (correcto) {
            return true;
        }

        System.out.println("✗ Usuario o contraseña incorrectos");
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
        historial.add((exitoso ? "Intento exitoso (OTP)" : "Intento fallido (OTP)"));
    }

    @Override
    public List<String> obtenerHistorial(String usuario) {
        return historial;
    }
}

