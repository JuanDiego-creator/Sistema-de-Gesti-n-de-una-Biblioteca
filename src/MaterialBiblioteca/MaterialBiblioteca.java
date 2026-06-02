package MaterialBiblioteca;
import Interface.IPrestamo;

public abstract class MaterialBiblioteca implements IPrestamo{
    //Atributos
    protected int codigo, anioPublicacion;
    protected String titulo, autor;
    protected boolean disponible = true;

    //Constructor
    public MaterialBiblioteca() {
    }
    
    //Getters y setters
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) throws Exception{
        if (anioPublicacion < 1900 || anioPublicacion > 2026) {
            throw new Exception("Anio de publicacion invalido. \n Intenta de nuevo: ");
        }
        this.anioPublicacion = anioPublicacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    
    
    
    public abstract double calcularMulta(int diasRetraso);
    
    public void mostrarInformacion(){
        System.out.println("Titulo: " + titulo
                + "\nAutor: " + autor
                + "\nAnio de publicacion: " + anioPublicacion
                + "\nCodigo: " + codigo
                + "\nDisponible: " + (disponible ? "Si": "No"));
    }
    
    @Override
    public abstract void prestar();

    @Override
    public abstract void devolver();
        
}
