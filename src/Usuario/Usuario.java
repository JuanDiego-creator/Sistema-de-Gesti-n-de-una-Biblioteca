package Usuario;

public class Usuario {
    //Atributos
    private int id, cedula, edad;
    private String nombres, direccionDomicilio;
    
    //Constructor
    public Usuario() {
    }
    
    //Getters y setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) throws Exception{
        if (edad < 0 || edad > 100) {
            throw new Exception("La edad no puede ser negativa ni mayor a 100.");
        }
        this.edad = edad;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getDireccionDomicilio() {
        return direccionDomicilio;
    }

    public void setDireccionDomicilio(String direccionDomicilio) {
        this.direccionDomicilio = direccionDomicilio;
    }
    
    //Metodos
    public void mostrarDatos(){
        System.out.println("ID: " + id
                + "\nCedula: " + cedula
                + "\nNombre: " + nombres
                + "\nEdad: " + edad
                + "\nDireccion de Domicilio: " + direccionDomicilio);
    }   
}
