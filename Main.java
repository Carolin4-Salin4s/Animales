public class Main{

    public static void main(String[] args){

        Padre padre= new Padre("Rambo", 4);
        padre.hacerSonido();
        System.out.println("--------------------------");
        Hija hija = new Hija("Tito",6,"Pittbull");
        hija.hacerSonido();
    }
}