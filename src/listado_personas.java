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
}