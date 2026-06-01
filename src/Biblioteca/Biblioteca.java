package Biblioteca;


import MaterialBiblioteca.MaterialBiblioteca;
import Prestamo.Prestamo;
import Usuario.Usuario;
import java.util.ArrayList;

public class Biblioteca{
    //Atribuos
    

    Usuario usuario;
    MaterialBiblioteca material;
    Prestamo prestamo;
    
    ArrayList<Usuario>  listaUsuarios = new ArrayList();
    ArrayList<MaterialBiblioteca>  listaMateriales = new ArrayList();
    ArrayList<Prestamo> listaPrestamos = new ArrayList(null);
    
    //Constructor
    public Biblioteca() {
    }
    
    //Getters y setters
    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public MaterialBiblioteca getMaterial() {
        return material;
    }

    public void setMaterial(MaterialBiblioteca material) {
        this.material = material;
    }

    public Prestamo getPrestamo() {
        return prestamo;
    }

    public void setPrestamo(Prestamo prestamo) {
        this.prestamo = prestamo;
    }

    public ArrayList<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public void setListaUsuarios(ArrayList<Usuario> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }

    public ArrayList<MaterialBiblioteca> getListaMateriales() {
        return listaMateriales;
    }

    public void setListaMateriales(ArrayList<MaterialBiblioteca> listaMateriales) {
        this.listaMateriales = listaMateriales;
    }

    public ArrayList<Prestamo> getListaPrestamos() {
        return listaPrestamos;
    }

    public void setListaPrestamos(ArrayList<Prestamo> listaPrestamos) {
        this.listaPrestamos = listaPrestamos;
    }
    
    
    //Metodos
    public void mostrarUsuarios(){
        for(Usuario u: listaUsuarios){
            u.mostrarDatos();
        }
    }
    
    public void mostrarMateriales(){
        for(MaterialBiblioteca m: listaMateriales){
            m.mostrarInformacion();
        }
    }
    
    public void mostrarPrestamos(){
        for (Prestamo p : listaPrestamos) {
        p.mostrarDatos();
        }
    }
    
    public void devolverMaterial(){
        
    }
    
    public void agregarUsuario(Usuario u){
        listaUsuarios.add(u);
    }
    
    public void agregarMaterial(MaterialBiblioteca m){
        listaMateriales.add(m);
    }
}
