package implementaciones;
/**
 *
 * @author Nito
 */
public class MainClass {

    public static void main(String[] args) {
        System.out.println("--- Implementacion de Arbol Genealogico ---");

        // 1. Crear objetos Familiar
        Familiar abueloPaterno = new Familiar("Jorge Perez", 85, "Contador", true, "CDMX");
        Familiar abuelaPaterna = new Familiar("Elena Salas", 82, "Ama de Casa", true, "Puebla");
        Familiar padre = new Familiar("Carlos Perez", 55, "Ingeniero", false, "CDMX");
        
        Familiar abueloMaterno = new Familiar("Roberto Gomez", 78, "Militar", false, "Monterrey");
        Familiar abuelaMaterna = new Familiar("Luisa Vega", 75, "Maestra", false, "Guadalajara");
        Familiar madre = new Familiar("Ana Gomez", 50, "Arquitecta", false, "Monterrey");
        
        Familiar juan = new Familiar("Juan Perez", 25, "Estudiante", false, "CDMX");
        
        // 2. Construir los subárboles (de abajo hacia arriba)
        // Arbol de Padres (usado como subarboles)
        BinaryTree<Familiar> tAbueloP = new BinaryTree<>(abueloPaterno);
        BinaryTree<Familiar> tAbuelaP = new BinaryTree<>(abuelaPaterna);
        BinaryTree<Familiar> tPadre = new BinaryTree<>(padre, tAbueloP, tAbuelaP);
        
        BinaryTree<Familiar> tAbueloM = new BinaryTree<>(abueloMaterno);
        BinaryTree<Familiar> tAbuelaM = new BinaryTree<>(abuelaMaterna);
        BinaryTree<Familiar> tMadre = new BinaryTree<>(madre, tAbueloM, tAbuelaM);
        
        // Arbol Genealógico Final (Juan como la raíz de su ascendencia)
        // El hijo (Juan) se enlaza con sus dos padres como subárboles.
        BinaryTree<Familiar> arbolGenealogico = new BinaryTree<>(juan, tPadre, tMadre);
        
        // 3. Mostrar y Probar
        System.out.println("\n--- Arbol Genealogico (Recorrido Inorden) ---");
        System.out.println(arbolGenealogico.toStringInOrder());
        
        // 4. Prueba de Búsqueda Recursiva (Punto 4)
        System.out.println("\n--- Prueba de Busqueda Recursiva ---");
        
        Familiar busqueda1 = new Familiar("Elena Salas", 0, "", false, ""); // Buscando a una abuela
        boolean encontrado1 = arbolGenealogico.buscarRecursivo(busqueda1);
        System.out.println("Se encontro a Elena Salas? " + encontrado1); // Esperado: true
        
        Familiar busqueda2 = new Familiar("Pedro Lopez", 0, "", false, ""); // Persona que no existe
        boolean encontrado2 = arbolGenealogico.buscarRecursivo(busqueda2);
        System.out.println("Se encontro a Pedro Lopez? " + encontrado2); // Esperado: false
        
        Familiar busqueda3 = new Familiar("Juan Perez", 0, "", false, ""); // Buscando la raíz
        boolean encontrado3 = arbolGenealogico.buscarRecursivo(busqueda3);
        System.out.println("Se encontro a Juan Perez? " + encontrado3); // Esperado: true
    }
}