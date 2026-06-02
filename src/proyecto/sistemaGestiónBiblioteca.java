package proyecto;

import Biblioteca.Biblioteca;
import Excepciones.DatosInvalidosException;
import Excepciones.LimitePrestamosException;
import Excepciones.MaterialInexistenteException;
import Excepciones.MaterialNoDisponibleException;
import MaterialBiblioteca.Libro;
import MaterialBiblioteca.MaterialBiblioteca;
import MaterialBiblioteca.Revista;
import MaterialBiblioteca.Tesis;
import Prestamo.Prestamo;
import Usuario.Docente;
import Usuario.Estudiante;
import Usuario.Usuario;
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
        int opcion, diasPermitidos = 0, diasUsados = 0;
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
                case 1:
                                int registrar = 0;
                                System.out.println("1. Estudiante");
                                System.out.println("2. Docente");
                                System.out.print("Que usuario deseas registrar?: ");
                                registrar = sc.nextInt();
                                switch (registrar) {
                                    case 1:
                                        student = new Estudiante();
                                        System.out.println(" \n==== INGRESAR ESTUDIANTE ====");
                                        System.out.print("ID: ");
                                        student.setId(sc.nextInt());
                                        sc.nextLine();

                                        System.out.print("Cedula: ");
                                        student.setCedula(sc.nextInt());
                                        sc.nextLine();

                                        System.out.print("Nombre: ");
                                        student.setNombres(sc.nextLine());

                                        int edadTemp = -1;
                                        do {
                                            try {
                                                System.out.print("Edad: ");
                                                edadTemp = sc.nextInt();
                                                sc.nextLine();
                                                student.setEdad(edadTemp);
                                            } catch (Exception e) {
                                                System.out.println("Error: " + e.getMessage());
                                                edadTemp = -1;
                                            }
                                        } while (edadTemp < 0 || edadTemp > 100);

                                        System.out.print("Direccion de domicilio: ");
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
                                        System.out.print("ID: ");
                                        teacher.setId(sc.nextInt());
                                        sc.nextLine();

                                        System.out.print("Cedula: ");
                                        teacher.setCedula(sc.nextInt());
                                        sc.nextLine();

                                        System.out.print("Nombre: ");
                                        teacher.setNombres(sc.nextLine());

                                        int edadTemp2 = -1;
                                        do {
                                            try {
                                                System.out.print("Edad: ");
                                                edadTemp2 = sc.nextInt();
                                                sc.nextLine();
                                                teacher.setEdad(edadTemp2);
                                            } catch (Exception e) {
                                                System.out.println("Error: " + e.getMessage());
                                                edadTemp2 = -1;
                                            }
                                        } while (edadTemp2 < 0 || edadTemp2 > 100);

                                        System.out.print("Direccion de domicilio: ");
                                        teacher.setDireccionDomicilio(sc.nextLine());

                                        System.out.print("Departamento: ");
                                        teacher.setDepartamento(sc.nextLine());

                                        System.out.print("Especialidad: ");
                                        teacher.setEspecialidad(sc.nextLine());
                                        System.out.println("!!Docente Registrado!!");

                                        biblioteca.agregarUsuario(teacher);
                                        break;

                                    default:
                                        throw new AssertionError();
                                }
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

                                        int anioTemp = -1;
                                        do {
                                            try {
                                                System.out.print("Anio de publicacion: ");
                                                anioTemp = sc.nextInt();
                                                sc.nextLine();
                                                book.setAnioPublicacion(anioTemp);
                                            } catch (Exception e) {
                                                System.out.println("Error: " + e.getMessage());
                                                anioTemp = -1;
                                            }
                                        } while (anioTemp < 1900 || anioTemp > 2026);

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

                                        int anioTemp2 = -1;
                                        do {
                                            try {
                                                System.out.print("Anio de publicacion: ");
                                                anioTemp2 = sc.nextInt();
                                                sc.nextLine();
                                                magazine.setAnioPublicacion(anioTemp2);
                                            } catch (Exception e) {
                                                System.out.println("Error: " + e.getMessage());
                                                anioTemp2 = -1;
                                            }
                                        } while (anioTemp2 < 1900 || anioTemp2 > 2026);

                                        System.out.print("Codigo: ");
                                        magazine.setCodigo(sc.nextInt());
                                        sc.nextLine();

                                        System.out.print("Categoria: ");
                                        magazine.setCategoria(sc.nextLine());

                                        System.out.print("Numero de Edicion: ");
                                        magazine.setNumeroEdicion(sc.nextInt());
                                        sc.nextLine();

                                        biblioteca.agregarMaterial(magazine);
                                        System.out.println("Revista registrada con exito...");
                                        break;

                                    case 3:
                                        thesis = new Tesis();
                                        System.out.println(" ==== INGRESAR TESIS ====");
                                        System.out.print("Titulo: ");
                                        thesis.setTitulo(sc.nextLine());

                                        System.out.print("Autor: ");
                                        thesis.setAutor(sc.nextLine());

                                        int anioTemp3 = -1;
                                        do {
                                            try {
                                                System.out.print("Anio de publicacion: ");
                                                anioTemp3 = sc.nextInt();
                                                sc.nextLine();
                                                thesis.setAnioPublicacion(anioTemp3);
                                            } catch (Exception e) {
                                                System.out.println("Error: " + e.getMessage());
                                                anioTemp3 = -1;
                                            }
                                        } while (anioTemp3 < 1900 || anioTemp3 > 2026);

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
                                }
                                break;

                case 3:
                    if (student != null || teacher != null){
                    biblioteca.mostrarUsuarios();
                    }else  {System.out.println("Debe registar primero un usuario..");}
                    break;

                case 4:
                    if (book != null || magazine != null || thesis != null){
                    biblioteca.mostrarMateriales();
                    }else {System.out.println("Registre primero los materiales!!");}
                    break;

                case 5:
                    try {
                      
                        if (student == null && teacher == null) {
                            throw new DatosInvalidosException();
                        }
                 
                        if (book == null && magazine == null && thesis == null) {
                            throw new DatosInvalidosException();
                        }
                     
                        if (biblioteca.getListaPrestamos().size() >= 3) {
                            throw new LimitePrestamosException();
                        }

                        loan = new Prestamo();
                        int a = 0, b = 0;
                        System.out.println(" \n==== SOLICITAR PRESTAMO ====");
                        System.out.print("Ingrese el nombre de usuario: ");
                        String nombreBuscar = sc.nextLine();

                        for (Usuario u : biblioteca.getListaUsuarios()) {
                            if (nombreBuscar.equalsIgnoreCase(u.getNombres())) {
                                encontradoU = nombreBuscar;
                                a = 1;
                            }
                        }

                        System.out.print("Ingrese el titulo del material: ");
                        String tituloBuscar = sc.nextLine();

                     
                        boolean existe = false;
                        for (MaterialBiblioteca m : biblioteca.getListaMateriales()) {
                            if (tituloBuscar.equalsIgnoreCase(m.getTitulo())) {
                                existe = true;
                                if (m.isDisponible()) {
                                    encontradoM = tituloBuscar;
                                    b = 1;
                                } else {
                                    throw new MaterialNoDisponibleException();
                                }
                            }
                        }

                        if (!existe) {
                            throw new MaterialInexistenteException();
                        }

                        if (a == 1 && b == 1) {
                            System.out.print("Cuantos dias va a utilizar el material?: ");
                            diasPermitidos = sc.nextInt();
                            sc.nextLine();

                            for (MaterialBiblioteca m : biblioteca.getListaMateriales()) {
                                if (encontradoM.equalsIgnoreCase(m.getTitulo())) {
                                    m.prestar();
                                }
                            }
                            loan.setUsuario(encontradoU);
                            loan.setMaterial(encontradoM);
                            biblioteca.getListaPrestamos().add(loan);
                            System.out.println("Prestamo realizado con exito.");
                        } else {
                            System.out.println("Usuario no encontrado...");
                        }

                    } catch (MaterialNoDisponibleException e) {
                        System.out.println("Error: " + e.getMensaje());
                    } catch (MaterialInexistenteException e) {
                        System.out.println("Error: " + e.getMensaje());
                    } catch (LimitePrestamosException e) {
                        System.out.println("Error: " + e.getMensaje());
                    } catch (DatosInvalidosException e) {
                        System.out.println("Error: " + e.getMensaje());
                    }
                    break;

                case 6:
                    try {
                        if (biblioteca.getListaPrestamos().isEmpty()) {
                            throw new DatosInvalidosException();
                        }

                        int d = 0;
                        System.out.println(" \n==== ENTREGA MATERIAL ====");
                        System.out.print("Ingrese el titulo del material: ");
                        String tituloDevolver = sc.nextLine();

                        for (MaterialBiblioteca m : biblioteca.getListaMateriales()) {
                            if (tituloDevolver.equalsIgnoreCase(m.getTitulo())) {
                                encontradoM = tituloDevolver;
                                d = 1;
                            }
                        }

                        if (d == 0) {
                            throw new MaterialInexistenteException();
                        }

                        System.out.print("Cuantos dias lo tuvo en total?: ");
                        diasUsados = sc.nextInt();
                        sc.nextLine();

                        int diasRetraso = diasUsados - diasPermitidos;

                        if (diasRetraso > 0) {
                            System.out.println("Tiene " + diasRetraso + " dias de retraso.");
                            for (MaterialBiblioteca m : biblioteca.getListaMateriales()) {
                                if (tituloDevolver.equalsIgnoreCase(m.getTitulo())) {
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

                    } catch (MaterialInexistenteException e) {
                        System.out.println("Error: " + e.getMensaje());
                    } catch (DatosInvalidosException e) {
                        System.out.println("Error: " + e.getMensaje());
                    }
                    break;

                case 7:
                    if (loan != null) {
                        biblioteca.mostrarPrestamos();
                    } else {
                        System.out.println("\nDebe registrar prestamos...");
                    }
                    break;

                case 8:
                    System.out.println("\nCerrando programa...");
                    System.out.println("BUEN DIA FUTUROS PROGRAMADORES");
                    break;

                default:
                    System.out.println("\nOpcion incorrecta...");
                    break;
            }

        } while (opcion != 8);
    }
}
