import java.util.Scanner;

public class Att_heranca {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        Animal al = new Animal(40.0, 5, 4);

        
        al.alimentar(50, "tartaruga");
        
        al.alimentar();

    }

}