import java.util.Scanner;
import models.Persona;
public class App {
    public static void main(String[] args) throws Exception {
        

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de personas: ");
        int n = sc.nextInt();
        sc.nextLine();

        Persona[] personas = new Persona[n];
        
        for (int i = 0; i < n; i++){
            
            System.out.println("Ingrese a la persona");

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            int edad;

            do { 
                
                System.out.println("Edad: ");
                edad = sc.nextInt();

                if (edad < 0){
                    System.out.println("La edad no puede ser negativa");
                }
                
            } while (edad < 0);

            sc.nextLine();
            personas[i] = new Persona(nombre, edad); 
        }

        BusquedaBinariaPersona.ordenar(personas);

        System.out.print("Valor la persona de la edad: ");
        int edadBuscar = sc.nextInt();

        int posicion = BusquedaBinariaPersona.buscar(personas, edadBuscar);

        if (posicion != -1){
            System.out.println("La persona con la edad " + edadBuscar + " es " + personas[posicion].getNombre());
        }else{
            System.out.println("Elemento no encontrado");
        }

    }
}
