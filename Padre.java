public class Padre{
    protected String nombre;
    protected int edad;

    public Padre(String nombre, int edad){
        this.nombre=nombre;
        this.edad=edad;
    }

    public hacerSonido(){
        System.out.println("El animal hace un sonido");
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Edad: "+this.edad);
    }

}