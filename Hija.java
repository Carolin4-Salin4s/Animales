public class Hija extends Padre{

    protected String raza;

    public Hija(String nombre, int edad, String raza){

        super(nombre,edad);

        this.raza=raza;
    }

    public hacerSonido(){
        System.out.println("Nuevo sonido");
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Edad: "+this.edad);
        System.out.println("Raza: "+this.raza);
    }
}