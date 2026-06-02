package Excepciones;

public class MaterialInexistenteException extends Exception {
    private String mensaje = "El material no existe en el sistema.";

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    
}