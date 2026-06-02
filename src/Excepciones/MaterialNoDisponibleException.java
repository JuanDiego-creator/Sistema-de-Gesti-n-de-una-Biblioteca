package Excepciones;

public class MaterialNoDisponibleException extends Exception {
    private String mensaje = "El material no está disponible para préstamo.";

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    
}