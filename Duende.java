public class Duende extends Personaje {
    public Duende(String nombre, int edad, String secreto) {
        super(nombre, edad, secreto);
    }

    @Override
    public void actuando() {
        System.out.println(getNombre() + " desaparece cosas magicamente");
    }
}
