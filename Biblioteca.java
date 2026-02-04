package biblioteca;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
public class Biblioteca {
	
	public ArrayList<Libro> listaDeLibros;
	public ArrayList<Socio> listaDeSocios;
	public ArrayList<String> historial;
	public Map <String, Prestamo> prestamos;
	
	
	//----------- AÑADIR LIBROS----------- //
	
	public Biblioteca() {
		this.listaDeLibros = new ArrayList<>();
		this.listaDeSocios = new ArrayList<>();
		this.prestamos = new HashMap<>();
		this.historial = new ArrayList<>();
	}
		
	public String añadirLibro(Libro libroNuevo) {
		for (Libro l : listaDeLibros) {
			if ((l.getIsbn().equals(libroNuevo.getIsbn()))) {
				return "Este libro ya existe, no se ha añadido.";
			}
		}
		listaDeLibros.add(libroNuevo);
		historial.add("Se ha añadido el libro: " + libroNuevo.getIsbn());
		return "Libro nuevo añadido";
	}
	 
	//----------- AÑADIR SOCIOS----------- //
	
	public String añadirSocio(Socio socioNuevo) {
		for (Socio s : listaDeSocios) {
			if ((s.getNombre().equals(socioNuevo.getNombre())) && (s.getCorreo().equals(socioNuevo.getCorreo()))) {
				return "Este socio ya existe, no se ha añadido.";
			}
		}
		listaDeSocios.add(socioNuevo);
		historial.add("Se ha añadido el socio: " + socioNuevo.getNombre());
		return "Socio nuevo añadido";
	}
	
	//----------- HACER PRESTAMOS ---------- //
	
	public String prestamoSolicitado(String socioPrestado, String libroPrestado) {
		
		if (prestamos.containsKey(socioPrestado)) {
			return "Ya tiene un libro a su nombre";
		}
		
		boolean socioExiste = false;
        for (Socio s : listaDeSocios) {
            if (s.getCorreo().equals(socioPrestado)) {
            	socioExiste = true;
                break;
            }
        }

        boolean libroExiste = false;
        for (Libro l : listaDeLibros) {
            if (l.getIsbn().equals(libroPrestado)) {
            	libroExiste = true;
            	l.prestado();
                break;
            }
        }
        
        
        Prestamo nuevoPrestamo = new Prestamo(socioPrestado, libroPrestado);
        prestamos.put(socioPrestado, nuevoPrestamo);
        historial.add("Se ha prestado el libro: " + libroPrestado);
        return "Prestamo realizado";
		}
	// ---------- DEVOLVER LIBROS --------- //
	
	public String devolucion(String correoSocio) {
		
		Prestamo isbn = prestamos.get(correoSocio);	
		
		if (prestamos.containsKey(correoSocio)) {
		prestamos.remove(correoSocio);
		} else return "Error: Este socio no tiene préstamos activos.";
		
		for (Libro l : listaDeLibros) {
            if (l.getIsbn().equals(correoSocio)) {
            	l.disponible();
                break;
            }
        }
			
		historial.add("Se ha devuelto el libro: " + isbn );
		return "Devolucion realizada";
		
	}
	
	// ---------- LEER LIBROS ---------- //
	
	public String verLibros() {
		String libros = "";
		for (Libro l : listaDeLibros) {
			libros = libros + l.estadoLibro() + "\n";
		}
		return libros;
	}
	
	// ---------- VER SOCIOS ---------- //
	
	public String verSocios() {
		String socios = "";
		for (Socio s : listaDeSocios) {
			socios = socios + s.verSocio() + "\n";
		}
		return socios;
	}
	
	// --------- VER HISTORIAL --------- //
	
	public String verHistorial() {
		for (int i = 0; i < historial.size(); i++) {
		    System.out.println((i + 1) + ". " + historial.get(i));
		}
		return "";
	}
	
	public String prestamos() {
	    String listado = "";

	    for (String correo : prestamos.keySet()) {
	      
	        Prestamo p = prestamos.get(correo);
	      
	        listado = listado + "Socio: " + correo + " tiene el libro ISBN: " + p.getIsbnLibro() + "\n";
	    }
	    return listado;
	}
	
	
}
