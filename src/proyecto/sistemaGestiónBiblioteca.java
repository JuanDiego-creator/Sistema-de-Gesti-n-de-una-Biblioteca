package proyecto;

import Biblioteca.Biblioteca;
import Interface.IPrestamo;
import MaterialBiblioteca.Libro;
import MaterialBiblioteca.MaterialBiblioteca;
import MaterialBiblioteca.Revista;
import MaterialBiblioteca.Tesis;
import Prestamo.Prestamo;
import Usuario.Docente;
import Usuario.Estudiante;
import Usuario.Usuario;
import java.util.ArrayList;
import java.util.Scanner;

public class sistemaGestiónBiblioteca {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Estudiante student = null;
        Docente teacher = null;
        Libro book = null;
        Revista magazine = null;
        Tesis thesis = null;
        Prestamo loan = null;
        
        Biblioteca biblioteca = new Biblioteca();
        int opcion,diasPermitidos = 0, diasUsados =0;
        String encontradoU = null, encontradoM = null;
        
        do {
            System.out.println("\n===BIENVENIDOS A LA BIBLIOTECA===");
            System.out.println("1. Registrar Usuario");
            System.out.println("2. Registrar Materiales");
            System.out.println("3. Consultar Usuarios");
            System.out.println("4. Consultar Materiales");
            System.out.println("5. Solicitar Prestamos");
            System.out.println("6. Entregar Material");
            System.out.println("7. Historial de Prestamos");
            System.out.println("8. Salir");
            System.out.print("Ingresa una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:  int registrar=0;
                        System.out.println("1. Estudiante");
                        System.out.println("2. Docente");
                        System.out.print("Que usuario deseas registrar?: ");
                        registrar = sc.nextInt();
                        switch (registrar) {
                            case 1:
                                student = new Estudiante();
                                System.out.println(" \n==== INGRESAR ESTUDIANTE ====");
                                System.out.print("Ingrese el ID: ");
                                student.setId(sc.nextInt());
                                sc.nextLine();
                                
                                System.out.print("Ingresa la cedula: ");
                                student.setCedula(sc.nextInt());
                                sc.nextLine();
                                
                                System.out.print("Ingresa tu nombre: ");
                                student.setNombres(sc.nextLine());
                                
                                System.out.print("Ingresa la edad: ");
                                student.setEdad(sc.nextInt());
                                sc.nextLine();
                                
                                System.out.print("Ingresa la direccion de domicilio: ");
                                student.setDireccionDomicilio(sc.nextLine());
                                
                                System.out.print("Carrera: ");
                                student.setCarrera(sc.nextLine());
                                
                                System.out.print("Semestre: ");
                                student.setSemestre(sc.nextLine());
                                System.out.println("!!Estudiante Registrado!!");
                                
                                biblioteca.agregarUsuario(student);
                                break;
                            case 2:
                                teacher = new Docente();
                                System.out.println(" \n==== INGRESAR DOCENTE ====");
                                System.out.print("Ingrese el ID: ");
                                teacher.setId(sc.nextInt());
                                sc.nextLine();
                                
                                System.out.print("Ingresa la cedula: ");
                                teacher.setCedula(sc.nextInt());
                                sc.nextLine();
                                
                                System.out.print("Ingresa tu nombre: ");
                                teacher.setNombres(sc.nextLine());
                                
                                System.out.print("Ingresa la edad: ");
                                teacher.setEdad(sc.nextInt());
                                sc.nextLine();
                                
                                System.out.print("Ingresa la direccion de domicilio: ");
                                teacher.setDireccionDomicilio(sc.nextLine());
                                
                                System.out.print("Departameno: ");
                                teacher.setDepartamento(sc.nextLine());
                                
                                System.out.print("Especialidad: ");
                                teacher.setEspecialidad(sc.nextLine());
                                System.out.println("!!Docente Registrado!!");
                                
                                biblioteca.agregarUsuario(teacher);
                                break;
                        default: throw new AssertionError();}
                        break;
                case 2:
                    System.out.println("1.-Registrar Libro"
                            + "\n2.-Registrar Revista"
                            + "\n3.-Registrar Tesis");
                    System.out.print("Ingrese una opcion: ");
                    int regis = sc.nextInt();
                    sc.nextLine();
                    switch (regis) {
                        case 1:
                            book = new Libro();
                            System.out.println(" \n==== INGRESAR LIBRO ===");
                            System.out.print("Titulo: ");
                            book.setTitulo(sc.nextLine());
                            
                            System.out.print("Autor: ");
                            book.setAutor(sc.nextLine());
                            
                            System.out.print("Anio de publicacion: ");
                            book.setAnioPublicacion(sc.nextInt());
                            sc.nextLine();
                            
                            System.out.print("Codigo: ");
                            book.setCodigo(sc.nextInt());
                            sc.nextLine();
                            
                            System.out.print("Genero: ");
                            book.setGenero(sc.nextLine());
                            
                            System.out.print("Numero de paginas: ");
                            book.setNumeroPaginas(sc.nextInt());
                            sc.nextLine();
                            
                            biblioteca.agregarMaterial(book);
                            System.out.println("Libro registrado con exito...");
                            break;
                        case 2:
                            magazine = new Revista();
                            System.out.println(" \n==== INGRESAR REVISTA ====");
                            System.out.print("Titulo: ");
                            magazine.setTitulo(sc.nextLine());
                            
                            System.out.print("Autor: ");
                            magazine.setAutor(sc.nextLine());
                            
                            System.out.print("Anio de publicacion: ");
                            magazine.setAnioPublicacion(sc.nextInt());
                            sc.nextLine();
                            
                            System.out.print("Codigo: ");
                            magazine.setCodigo(sc.nextInt());
                            sc.nextLine();
                            
                            System.out.print("Categoria: ");
                            magazine.setCategoria(sc.nextLine());
                            
                            System.out.print("Numero de Edicion: ");
                            magazine.setNumeroEdicion(sc.nextInt());
                            sc.nextLine();
                            
                            biblioteca.agregarMaterial(magazine);
                            System.out.println("Revista registrado con exito...");
                            break;
                        case 3:
                            thesis = new Tesis();
                            System.out.println(" ==== INGRESAR TESIS ====");
                            System.out.print("Titulo: ");
                            thesis.setTitulo(sc.nextLine());
                            
                            System.out.print("Autor: ");
                            thesis.setAutor(sc.nextLine());
                            
                            System.out.print("Anio de publicacion: ");
                            thesis.setAnioPublicacion(sc.nextInt());
                            sc.nextLine();
                            
                            System.out.print("Codigo: ");
                            thesis.setCodigo(sc.nextInt());
                            sc.nextLine();
                            
                            System.out.print("Tema: ");
                            thesis.setTema(sc.nextLine());
                            
                            System.out.print("Departamento: ");
                            thesis.setDepartamento(sc.nextLine());
                            
                            biblioteca.agregarMaterial(thesis);
                            System.out.println("Tesis registrada con exito...");
                            break;
                        default:
                            System.out.println("Opcion incorrecta...");
                            break;
                    }break;
                case 3:
                    biblioteca.mostrarUsuarios();
                    break;
                case 4:
                    biblioteca.mostrarMateriales();
                    break;
                case 5:
                    loan = new Prestamo();
                    int a = 0, b = 0;
                    if(student != null || teacher != null){
                        if(book != null || teacher != null || thesis != null){
                            System.out.println(" \n==== SOLICITAR PRESTAMO ====");
                            System.out.print("Ingrese el nombre de usuario: ");
                            String nombreBuscar = sc.nextLine();
                    
                            for(Usuario u: biblioteca.getListaUsuarios()){
                                if(nombreBuscar.equalsIgnoreCase(u.getNombres())){
                                    encontradoU = nombreBuscar;
                                    a = 1;
                                }
                            }

                            System.out.print("Ingrese el titulo del material: ");
                            String tituloBuscar = sc.nextLine();
                            for(MaterialBiblioteca m: biblioteca.getListaMateriales()){
                                if(tituloBuscar.equalsIgnoreCase(m.getTitulo())){
                                    if(m.isDisponible() == true){
                                        encontradoM = tituloBuscar;
                                        b = 1;
                                    }else{
                                        System.out.println("El libro no esta disponible...");
                                    }
                                }
                            }
                    
                            if(a == 1 && b == 1){
                                System.out.print("Cuantos dias va a utilizar el material?: ");
                                diasPermitidos = sc.nextInt();
                        
                                for (MaterialBiblioteca m : biblioteca.getListaMateriales()) {
                                    if (encontradoM.equalsIgnoreCase(m.getTitulo())) {
                                        m.prestar();
                                    }   
                                }
                                loan.setUsuario(encontradoU);
                                loan.setMaterial(encontradoM);
                                biblioteca.getListaPrestamos().add(loan);
                            }else{
                                System.out.println("Usuario o material no encontrado...");
                            }
                        }else{
                            System.out.println("\nDebe ingresar material...");
                        }
                    }else{
                        System.out.println("\nDebe ingresar usuario o material...");
                    }
                    break;
                case 6:
                    int d = 0;
                    if(biblioteca.getListaPrestamos() != null){
                        System.out.println(" \n==== ENTREGA MATERIAL ====");
                    
                        System.out.print("Ingrese el titulo del material: ");
                        String tituloDevolver = sc.nextLine();
                        for(MaterialBiblioteca m: biblioteca.getListaMateriales()){
                            if(tituloDevolver.equalsIgnoreCase(m.getTitulo())){
                                encontradoM = tituloDevolver;
                                d = 1;
                                }
                            }
                                
                        if(d == 1){
                            System.out.print("Cuantos dias lo tuvo en total?: ");
                            diasUsados = sc.nextInt();
        
                            int diasRetraso = diasUsados - diasPermitidos;
        
                            if (diasRetraso > 0) {
                                System.out.println("Tiene " + diasRetraso + " dias de retraso.");
                                for(MaterialBiblioteca m: biblioteca.getListaMateriales()){
                                    if(tituloDevolver.equalsIgnoreCase(m.getTitulo())){
                                        System.out.println("Multa: " + m.calcularMulta(diasRetraso));
                                        }
                                    }
                                } else {
                                    System.out.println("Entregado a tiempo. Sin multas.");
                                }
                        
                            for (MaterialBiblioteca m : biblioteca.getListaMateriales()) {
                                if (encontradoM.equalsIgnoreCase(m.getTitulo())) {
                                    m.devolver();
                                }
                            }
                        }
                    }else{System.out.println("Debe ingresar un prestamo...");}
                    
                    break;
                case 7:
                    if(loan != null){
                    biblioteca.mostrarPrestamos();    
                    }else{
                        System.out.println("\nDebe registrar prestamos...");
                    }
                    break;
                case 8:
                    System.out.println("\nCerrando programa...");
                    break;
                default:
                    System.out.println("\nOpcion incorrecta...");
                    break;
            }
            
        } while (opcion != 8);     
    }   
}