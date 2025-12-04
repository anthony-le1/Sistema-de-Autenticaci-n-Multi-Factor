public class Main {
    public static void main(String[] args) {

        System.out.println("=== SISTEMA DE AUTENTICACIÓN ===");

        //AUTENTICACIÓN BÁSICA
        System.out.println("\n--- Autenticación Básica ---");
        AutenticacionBasica basic = new AutenticacionBasica("admin", "admin123");

        basic.autenticar("admin", "admin123");
        basic.autenticar("admin", "wrongpass");

        // Mostrar historial
        System.out.println("\n--- Historial de Usuario: admin ---");
        for (String h : basic.obtenerHistorial("admin")) {
            System.out.println(h);
        }

        // AUTENTICACIÓN OTP
        System.out.println("\n--- Autenticación OTP ---");
        AutenticacionOTP otp = new AutenticacionOTP("juan.gonzalez", "secure456");

        otp.autenticar("juan.gonzalez", "secure456");
        String codigo = otp.generarCodigoVerificacion();
        otp.verificarCodigo(codigo);

        //AUTENTICACIÓN BIOMÉTRICA
        System.out.println("\n--- Autenticación Biométrica ---");
        AutenticacionBiometrica bio = new AutenticacionBiometrica("maria.lopez",
                "huella123", "rostroABC");

        bio.autenticar("maria.lopez", "huella123");

        //BLOQUEO
        System.out.println("\n--- Prueba de Bloqueo ---");
        AutenticacionBasica bloqueo = new AutenticacionBasica("user", "1234");

        bloqueo.autenticar("user", "x");
        bloqueo.autenticar("user", "x");
        bloqueo.autenticar("user", "x");
        bloqueo.autenticar("user", "x");
    }
}

