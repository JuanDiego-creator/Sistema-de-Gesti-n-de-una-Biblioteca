
package MaterialBiblioteca;

import Interface.IPrestamo;

public class Tesis extends MaterialBiblioteca implements IPrestamo{
    //Atributos
    private String tema, departamento;
    
    //Constructor 
    public Tesis() {
    }
    
    //Getters y setters
    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
    //Metodos
    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 1.5;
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

    @Override
    public void mostrarInformacion() {
        System.out.println(" ==== TESIS ====");
        super.mostrarInformacion(); 
        System.out.println("Tema: " + tema
                + "\nDepartamento: " + departamento);
    }
    
    
}
