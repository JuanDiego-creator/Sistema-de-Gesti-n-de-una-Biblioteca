package Excepciones;

public class DatosInvalidosException extends Exception {
    private String mensaje = "Los datos ingresados son inválidos.";

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    
    
}