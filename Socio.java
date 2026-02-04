package biblioteca;

public class Socio {
	
	private static int idContador = 1;
		
	private int id;
	private String nombre;
	private String correo;
	private int limite;
	
	public Socio (String nombre, String correo) {		
		this.id = idContador++;
		this.nombre = nombre;
		this.correo = correo;	
		this.limite = 1;
	}
	
	public String getNombre() {
		return this.nombre;
	}
	
	public String getCorreo() {
		return this.correo;
	}
	
	public String verSocio() {
		return "Id: " + this.id + " Nombre: " + this.nombre + " Correo: " + this.correo + " Limite: " + this.limite;
	}
	
}
