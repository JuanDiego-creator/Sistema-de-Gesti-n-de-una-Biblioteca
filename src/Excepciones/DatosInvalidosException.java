package Excepciones;

public class DatosInvalidosException extends Exception {
    private String mensaje = "Datos invalidos";

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    
    
}