package opgave02;

public class Test {
    public static void main(String[] args) {
        Skole skole1 = new Skole("Skole1");
        Studerende studerende1 = new Studerende(1,"Jens");
        studerende1.addKarakterer(10);
        studerende1.addKarakterer(6);
        studerende1.addKarakterer(4);
        skole1.addStuderende(studerende1);
        System.out.println(skole1);
        System.out.println("Skole1 gennemsnit: " + skole1.gennemsnit());
    }
}
