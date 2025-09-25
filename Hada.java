public class Hada extends Personaje {
    public Hada(String nombre, int edad, String secreto) {
        super(nombre, edad, secreto);
    }

    @Override
    public void actuando() {
        System.out.println(getNombre() + "vuela y riega polvillo de hadas");
    }
}
