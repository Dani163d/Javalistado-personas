import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class listado_personas {
    public static void main(String[] args) {
        Scanner consola = new Scanner(System.in);
        //definimos la lista fuera del ciclo while
        List<Persona> personas = new ArrayList<>();
        //empezamos con el menu
        var salir = false;
        while (!salir) {
            mostrarMenu();
            try {
                salir = ejecutarOperacion(consola, personas);
            } catch (Exception e) {
                System.out.println("Ocurrio un error: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private static void mostrarMenu(){
        // mostramos las opciones
        System.out.println("""
                Listado Personas
                1. Agregar
                2. Listar
                3. Salir
                """);
        System.out.print("eleije una opcion: ");
    }

    private static  boolean ejecutarOperacion(Scanner consola, List<Persona> personas) {
        var opcion = Integer.parseInt(consola.nextLine());
        var salir = false;
        // revisamos la opcion proporcionada
        switch (opcion) {
            case 1 -> {//agregar persona a la lista
                System.out.print("Proporciona el nombre: ");
                var nombre = consola.nextLine();
                System.out.print("Proporciona el telefono: ");
                var tel = consola.nextLine();
                System.out.print("Proporciona el email: ");
                var email = consola.nextLine();
                //crear el objeto persona
                var persona = new Persona(nombre, tel, email);
                // lo agragamos a la lista
                personas.add(persona);
                System.out.println("la lista tiene: " + personas.size() + " elementos");
            } // final de cased 1
            case 2 -> {// listar las personas
                System.out.println("listado de personas: ");
                personas.forEach(System.out::println);
            } // final case 2
            case 3 -> { // salimos de ciclo
                System.out.println("Hata pronto...");
                salir = true;
            }
            default -> System.out.println("Opcion erronea: " + opcion);
        } // fin de switch
        return salir;
    }
}
