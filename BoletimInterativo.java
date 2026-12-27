import java.util.Scanner; 
import java.util.ArrayList;
import java.util.Locale;

public class BoletimInterativo{ 
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        leitor.useLocale(Locale.US); 
        ArrayList<Double> notas = new ArrayList<>(); 
        for (int i = 1; i <= 5; i++) {
System.out.print("Digite a nota " + i + " : "); 
double nota = leitor.nextDouble(); 
notas.add(nota);     
} 
System.out.println("Notas digitadas: " + notas); 

    } 
}