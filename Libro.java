package biblioteca;

public class Libro {
	private String isbn;
	private String titulo;
	private String autor;
	private int dia;
	private int mes;
	private int año;
	private boolean disponibilidad = true;
	
	public Libro(String isbn, String titulo, String autor, int dia, int mes, int año) {
		this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.dia = dia;
        this.mes = mes;
        this.año = año;
        this.disponibilidad = true;	
	}	
	
	public boolean disponibilidad() {
		return this.disponibilidad;
	}
	
	public void prestado() {
		this.disponibilidad = false;
	}
	
	public void disponible() {
		this.disponibilidad = true;
	}
	
	public String getIsbn() {
		return this.isbn;
	}
	
	public String estadoLibro() {
		String libroEstado;
        if (this.disponibilidad == true) {
            libroEstado = "disponible";
        } else {
            libroEstado = "prestado";
        }
        return "ISBN: " + this.isbn + "," + " Título: " + this.titulo + "," + " Autor: " + this.autor + "," + 
        " Fecha: " + this.dia +"/" + this.mes + "/" + this.año + "," + " Está " + libroEstado;
	}
}
