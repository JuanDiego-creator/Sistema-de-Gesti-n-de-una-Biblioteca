package Usuario;

public class Estudiante extends Usuario{
    //Atributos
    private String carrera, semestre;
    
    //Constructor
    public Estudiante() {
    }
    
    //Getters y setters
    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }
    
    //Metodos

    @Override
    public void mostrarDatos() {
        System.out.println(" ==== ESTUDIANTE ====");
        super.mostrarDatos();
        System.out.println("Carrera: " + carrera
                + "\nSemestre: " + semestre);
    
    }
    
}
