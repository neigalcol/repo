package biblioteca;

public class Libro {

    private boolean prestado = false;
    private int isbn;
    private String nombre;
    private String autor;

    public int getIsbn(){
        return isbn;
    }

    public void setIsbn(int isbn){
        this.isbn = isbn;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getAutor(){
        return autor;
    }

    public void setAutor(String autor){
        this.autor = autor;
    }

    public void prestamo(){
        if (prestado == false) {
            prestado = true;
        }
    }

    public void devolucion(){
        if (prestado == true){
            prestado = false;
        }
    }

    public String toString(){
        String estado;
        if (prestado){
            estado = "prestado";
        } else {
            estado = "disponible";
        }
        return autor + nombre + isbn + estado;
    }

}
