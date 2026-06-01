package Prestamo;


public class Prestamo{
    //Atributos
    private String usuario, material, fechaPrestamo, fechaDevolucion;
    private double multa;
    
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

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(String fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(String fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public double getMulta() {
        return multa;
    }

    public void setMulta(double multa) {
        this.multa = multa;
    }
    
    //Metodos
    public void mostrarDatos() {
        System.out.println(" \n==== HISTORIAL DE PRESTAMOS REALIZADOS ====");
        System.out.println("Usuario  : " + usuario);
        System.out.println("Material : " + material);
        //System.out.println("Fecha prestamo : " + fechaPrestamo);
        //System.out.println("Fecha Devolucion: " + fechaDevolucion);
    }
}
