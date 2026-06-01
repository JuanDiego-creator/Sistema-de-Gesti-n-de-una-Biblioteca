package MaterialBiblioteca;

import Interface.IPrestamo;

public class Revista extends MaterialBiblioteca implements IPrestamo{
    //Atributos
    private String categoria;
    private int numeroEdicion;

    //Constructor
    public Revista() {
    }
    
    //Getters y setters
    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    
    //Metodos
    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 1;
    }

    @Override
    public void devolver() {
        disponible = true;
        System.out.println("Revista devuelto con exito...");
    }

    @Override
    public void prestar() {
        disponible = false;
        System.out.println("Revista prestado con exito...");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println(" ==== REVISTA ====");
        super.mostrarInformacion(); 
        System.out.println("Categoria: " + categoria
                + "\nNumero de Edicion: " + numeroEdicion);
    }
    
    
}
