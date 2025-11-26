public class Login {
    private String username;
    private String password;
    
    public Login(String username, String password) {
        this.username = username;
        this.password = password;
    }
    
    public boolean authenticate() {
        // Simulación de autenticación
        if (username != null && password != null) {
            // Lógica de validación contra base de datos
            System.out.println("Autenticando usuario: " + username);
            return validateCredentials(username, password);
        }
        return false;
    }
    
    private boolean validateCredentials(String user, String pass) {
        // Simulación de validación
        // En producción, esto consultaría la base de datos
        return user.length() > 0 && pass.length() >= 8;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
}
