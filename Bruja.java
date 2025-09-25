public class Bruja extends Personaje {
    public Bruja(String nombre, int edad, String secreto) {
        super(nombre, edad, secreto);
    }

    @Override
    public void actuando() {
        System.out.println(getNombre() + "convierte todo lo que toca en sapos");
    }
}
