import java.util.Scanner; 
import java.util.Locale;

public class BoletimInterativo{ 
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        leitor.useLocale(Locale.US);
        System.out.print("Digite uma nota:"); 
        double nota = leitor.nextDouble();
        System.out.println("Você digitou:"+ nota);


    } 
}