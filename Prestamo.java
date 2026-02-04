package biblioteca;

public class Prestamo {
    private static int idContador = 1;
    private int id;
    private String correoSocio;
    private String isbnLibro;

    public Prestamo(String correoSocio, String isbnLibro) {
        this.id = idContador++;
        this.correoSocio = correoSocio;
        this.isbnLibro = isbnLibro;
    }

    public int getId() {
        return id;
    }

    public String getCorreoSocio() {
        return correoSocio;
    }

    public String getIsbnLibro() {
        return isbnLibro;
    }
}