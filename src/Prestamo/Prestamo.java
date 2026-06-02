package Prestamo;


public class Prestamo{
    //Atributos
    private String usuario, material;
    
    //Constructor
    public Prestamo() {
    }
    
    //Getters y setters
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    //Metodos
    public void mostrarDatos() {
        System.out.println(" \n==== HISTORIAL DE PRESTAMOS REALIZADOS ====");
        System.out.println("Usuario  : " + usuario);
        System.out.println("Material : " + material);

    }
}
