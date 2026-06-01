package MaterialBiblioteca;

import Interface.IPrestamo;
import MaterialBiblioteca.MaterialBiblioteca;

public class Libro extends MaterialBiblioteca implements IPrestamo{
    //Atributos
    private String genero;
    private int numeroPaginas;
    
    //Constructor
    public Libro() {
    }
    
    //Getters y setters
    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    
    //Metodos
    @Override
    public void mostrarInformacion() {
        System.out.println(" ==== LIBRO ====");
        super.mostrarInformacion(); 
        System.out.println("Genero: " + genero
                + "\nNumero de paginas: " + numeroPaginas);
    }
    
    
    @Override
    public double calcularMulta(int diasRetraso) {
        
        return diasRetraso * 0.50;
        
    }

    @Override
    public void devolver() {
        disponible = true;
        System.out.println("Libro devuelto con exito...");
    }

    @Override
    public void prestar() {
        disponible = false;
        System.out.println("Libro prestado con exito...");
    }
    
}
