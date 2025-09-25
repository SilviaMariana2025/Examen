public class Personaje {
    private String nombre;
    private  Integer edad;
    private String secreto;

    public Personaje(String nombre, Integer edad, String secreto) {
        this.nombre = nombre;
        this.edad = edad;
        this.secreto = secreto;
    }
    public String getNombre() {
        return this.nombre;
    }
    public Integer getEdad() {
        return this.edad;
    }
    public String getSecreto() {
        return this.secreto;
    }
    public void actuando() {
        System.out.println(nombre + " asi actua el personaje");
    }
}
