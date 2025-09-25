import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println(" entrar a el reino lejano");
        System.out.print(" poner el nombre del personaje  ");
        String nombre = sc.nextLine();

        System.out.print("el secreto de este personaje es: ");
        String secreto = sc.nextLine();

        System.out.print("poner la edad del personaje: ");
        int edad = sc.nextInt();
        sc.nextLine(); 

        System.out.println("elegir el personaje:");
        System.out.println("1. Hada");
        System.out.println("2. Bruja");
        System.out.println("3. Duende");
        int opcion = sc.nextInt();

        Personaje personaje = null;

        switch (opcion) {
            case 1:
                personaje = new Hada(nombre, edad, secreto);
                break;
            case 2:
                personaje = new Bruja(nombre, edad, secreto);
                break;
            case 3:
                personaje = new Duende(nombre, edad, secreto);
                break;
            default:
                System.out.println("No existe opción");
                System.exit(0);
        }

        System.out.println(" se creo el nuevo personaje: " 
                           + personaje.getNombre() + " (" 
                           + personaje.getEdad() + " años )");
        System.out.println("el secreto oculto del persoanje es: " 
                           + personaje.getSecreto());

        System.out.print("el personaje tiene este poder: ");
        personaje.actuando();

        sc.close();
    }
}
