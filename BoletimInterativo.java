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
double media = calcularMedia(notas);
System.out.println("Media: " + media); 
double maior = maiorNota(notas);
System.out.println("Maior nota: "+ maior);
double menor = menorNota(notas);
System.out.println("Menor nota: " + menor);
int acima = contarAcimaDaMedia(notas,media);
System.out.println("Acima da media: " + acima);
if (media >= 6.0) {
    System.out.println("Situacao: Aprovado");

} else{ 
  System.out.println("Situacao: Recuperacao");   
}






    }
    static double calcularMedia(ArrayList<Double> notas) {
        double soma = 0;
        for (double nota : notas){
            soma += nota;

        } 
        return soma / notas.size();

    }  
    static double maiorNota(ArrayList<Double> notas) {
        double maior = notas.get(0) ; 
        for (double nota : notas) {
            if (nota > maior) {
                maior = nota;

            }
        } 
        return maior;  

    } 
    static double menorNota(ArrayList<Double> notas) {
        double menor = notas.get(0);
        for (double nota : notas) {
            if (nota < menor) {
                menor = nota;

            }
        }
        return menor;

    } 
    static int contarAcimaDaMedia(ArrayList<Double> notas, double media) {
        int acima = 0;
        for (double nota : notas) {
            if (nota > media) {
                acima++;

            }
        } 
        return acima;

    }
}