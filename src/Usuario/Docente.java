package Usuario;

import Usuario.Usuario;

public class Docente extends Usuario{
    //Atributos
    private String departamento, especialidad;
    
    //Constructor
    public Docente() {
    }
    
    //Getters y setters
    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    //Metodos
    @Override
    public void mostrarDatos() {
        System.out.println(" ==== DOCENTE ====");
        super.mostrarDatos(); 
        System.out.println("Departamento: " + departamento
                + "\nEspecialidad" + especialidad);
    }
    
}
