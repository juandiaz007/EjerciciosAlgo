package ejercicioPersonas;

public class Persona implements Comparable<Persona> {
    private String nombre;
    private int edad;
    private char sexo;

    public Persona(String nombre, int edad, char sexo) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
    }

    public String getNombre() { return nombre; }

    @Override
    public int compareTo(Persona otra) {

        return this.nombre.compareTo(otra.getNombre());
    }

}
