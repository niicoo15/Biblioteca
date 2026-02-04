package biblioteca;
import java.util.InputMismatchException;
import java.util.Scanner;


public class InterfazBiblioteca {
	
		Scanner sc = new Scanner(System.in);
		
		// ---------- VALIDAR NUMERO ------------------
		
		public int validarNumero() {
			while (true) {
			    try {
			        return sc.nextInt(); 
			    } catch (InputMismatchException errorNumero) {
			        System.out.println("Error, no has introducido un numero.");
			        sc.next(); 
			        System.out.print("Intentalo de nuevo: ");
			        System.out.println();
			    }
			}
		}
		
		public int opcion(Biblioteca biblio) {
			System.out.println("¿Qué quieres hacer?: ");
			System.out.println("1. Dar de alta libros.");
			System.out.println("2. Dar de alta socios.");
			System.out.println("3. Prestar libros.");
			System.out.println("4. Devolver libros.");
			System.out.println("5. Consultar listados.");
			System.out.println("6. Salir.");
			return validarNumero();
		}
		
		public void altaLibros(Biblioteca biblio) {
			System.out.print("¿Cuantos libros quieres añadir?: ");
			int cantidadLibros = sc.nextInt();
			for (int i = 0; i < cantidadLibros; i++) {
				System.out.println("Añade un libro nuevo: ");
				
				System.out.print("ISBN: ");
				String isbn = sc.next();
				
				System.out.print("Titulo :");
				String titulo = sc.next();
				
				System.out.print("Autor: ");
				String autor = sc.next();
				
				int dia = 0;
				int mes = 0;
				int año = 0;
		        boolean fechaCorrecta = false;
				while(fechaCorrecta == false) {
					try {
						System.out.print("Dia: ");
						dia = sc.nextInt();
						
						System.out.print("Mes: ");
						mes = sc.nextInt();
						
						System.out.print("Año: ");
						año = sc.nextInt();	
						fechaCorrecta = true;
					} catch (InputMismatchException errorNumero) {
			            System.out.println("Error, no has introducido un numero.");
			            sc.next(); 
			            System.out.print("Intentalo de nuevo: ");
			            System.out.println();
			        } 
				}
				Libro libro1 = new Libro(isbn, titulo, autor, dia, mes, año);
				System.out.println(biblio.añadirLibro(libro1));
		}
			
	}
		public void altaSocio(Biblioteca biblio) {
			System.out.println("¿Como te llamas?");
			String nombre = sc.next();
			
			System.out.println("¿Cual es tu correo?");
			String correo = sc.next();
			
			Socio socio1 = new Socio(nombre, correo);
			System.out.println(biblio.añadirSocio(socio1));
		}
		
		public void prestarLibros(Biblioteca biblio) {
			System.out.println("¿Que socio eres? Introduce tu correo: ");
			String socioPrestado = sc.next();
			System.out.println("¿Que libro quieres? Introduce el isbn: ");
			System.out.println(biblio.verLibros());
			String libroPrestado = sc.next();
			
			System.out.println(biblio.prestamoSolicitado(socioPrestado, libroPrestado));
		}
		
		public void devolverLibros(Biblioteca biblio) {
			System.out.println("Escribe tu correo: ");
			String devolucion = sc.next();
			
			System.out.println(biblio.devolucion(devolucion));
		}
		
		public void consultarListados(Biblioteca biblio) {
			System.out.println("¿Que quieres ver?");
			System.out.println("1. Historial");
			System.out.println("2. Socios");
			System.out.println("3. Libros");
			System.out.println("4. Prestamos");
			int ver = validarNumero();
			switch(ver) {
				case 1 -> {
					System.out.println(biblio.verHistorial());
					}
				case 2 -> {
					System.out.println(biblio.verSocios());
					}
				case 3 -> {
					System.out.println(biblio.verLibros());
					}
				case 4 -> {
					System.out.println(biblio.prestamos());
					}
				}	
		}
		
		public void precarga(Biblioteca biblio) {
			biblio.añadirLibro(new Libro("111", "Don Quijote", "Cervantes", 1, 1, 2024));
			biblio.añadirLibro(new Libro("222", "El Principito", "Saint-Exupery", 2, 2, 2023));
			biblio.añadirLibro(new Libro("333", "Java 1", "Programador", 3, 3, 2024));
			biblio.añadirLibro(new Libro("444", "Java 2", "Experto", 4, 4, 2025));
			biblio.añadirLibro(new Libro("555", "Harry Potter", "Rowling", 5, 5, 2002));
			biblio.añadirLibro(new Libro("666", "Cien años Soledad", "Marquez", 6, 6, 2004));
			biblio.añadirSocio(new Socio("Pepe", "pepe@mail.com"));
			biblio.añadirSocio(new Socio("Ana", "ana@mail.com"));
			biblio.añadirSocio(new Socio("Luis", "luis@mail.com"));
			biblio.prestamoSolicitado("pepe@mail.com", "111");
			biblio.prestamoSolicitado("ana@mail.com", "222");
		}
}

