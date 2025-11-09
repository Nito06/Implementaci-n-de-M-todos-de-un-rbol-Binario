package implementaciones;

/**
 *
 * @author Nito
 */
public class Familiar {
    private String nombre;
    private int edad;
    private String ocupacion;
    private boolean finado; // Usaremos boolean para 'Finado'
    private String lugarNacimiento;

    public Familiar(String nombre, int edad, String ocupacion, boolean finado, String lugarNacimiento) {
        this.nombre = nombre;
        this.edad = edad;
        this.ocupacion = ocupacion;
        this.finado = finado;
        this.lugarNacimiento = lugarNacimiento;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }
    public int getEdad() {
        return edad;
    }
    public String getOcupacion() {
        return ocupacion;
    }
    public boolean isFinado() {
        return finado;
    }
    public String getLugarNacimiento() {
        return lugarNacimiento;
    }
    
    /**
     * Sobreescribimos toString para facilitar la impresion del dato.
     */
    @Override
    public String toString() {
        return nombre + " (" + edad + (finado ? ", Finado)" : ")");
    }
    
    /**
     * Sobreescribimos equals para la función de búsqueda recursiva.
     * La comparación se realiza por el Nombre.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Familiar familiar = (Familiar) obj;
        return nombre.equals(familiar.nombre); 
    }
}