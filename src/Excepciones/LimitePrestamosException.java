package Excepciones;

public class LimitePrestamosException extends Exception {
    private String mensaje = "Se ha excedido el límite de préstamos permitidos.";

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    
}