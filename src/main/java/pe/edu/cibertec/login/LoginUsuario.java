package pe.edu.cibertec.login;

/**
 * App de Login - Diego Castaneda - dcastadev
 * Lenguaje de Programacion II - CIBERTEC
 */
public class LoginUsuario {

    private String usuario;
    private String password;

    public LoginUsuario(String usuario, String password) {
        this.usuario = usuario;
        this.password = password;
    }

    public boolean autenticar(String usuario, String password) {
        return this.usuario.equals(usuario) && this.password.equals(password);
    }

    public static void main(String[] args) {
        LoginUsuario login = new LoginUsuario("dcastadev", "1234");
        boolean resultado = login.autenticar("dcastadev", "1234");
        System.out.println("Login exitoso: " + resultado);
    }
}