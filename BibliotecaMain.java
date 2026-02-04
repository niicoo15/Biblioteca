package biblioteca;
import java.util.Scanner;
public class BibliotecaMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Biblioteca biblio = new Biblioteca();
		InterfazBiblioteca interfaz = new InterfazBiblioteca();
		
		interfaz.precarga(biblio);
		
		int exit = 0;
		
		do {	
			int opcion = interfaz.opcion(biblio);		
			switch(opcion) {
				case 1 -> {
					interfaz.altaLibros(biblio);				
				}				
				case 2 -> {					
					interfaz.altaSocio(biblio);   								
				}			
				case 3 ->{		
					interfaz.prestarLibros(biblio);
				}
				
				case 4 ->{				
					interfaz.devolverLibros(biblio);						
				}			
				case 5 -> {			
					interfaz.consultarListados(biblio);	
				}	
				case 6 -> {
					System.out.println("Has salido de la biblioteca.");
					exit++;
				}
			}
		} while (exit == 0);	
	}
}
