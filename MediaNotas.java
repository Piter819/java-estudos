import java.util.ArrayList;
public class MediaNotas{
    public static void main ( String[]args) {
        ArrayList<Double> notas = new ArrayList<>();
        notas.add(7.0);
        notas.add(8.0);
        notas.add(5.0);
        notas.add(9.0);
        notas.add(6.0); 
double media= calcularMedia(notas);        System .out.println("Media: "+ media);
   int acima = contarAcimaDaMedia(notas, media);     
   System.out.println("Acima da media:"+ acima);

double maior = maiorNota(notas);            System.out.println("Maior nota : "+ maior);
double menor =menorNota(notas);            System.out.println("Menor nota:" + menor);

        } 
        static double calcularMedia(ArrayList<Double> notas) {
            double soma = 0; 
            for  (double nota : notas) {
                soma += nota;

            }
            return soma /notas.size();
        }
        static double maiorNota(ArrayList<Double> notas) {
            double maior = notas.get(0) ;
            for(double nota : notas) {
                if (nota> maior) {
                    maior = nota;
                }
            } 
            return maior;
        }   
static double menorNota(ArrayList<Double> notas) {
double menor = notas.get(0);
for (double nota : notas){
    if (nota < menor) {
        menor = nota;

    }
}
return menor ;
}

static int contarAcimaDaMedia(ArrayList<Double> notas, double media) {
    int acima = 0;
    for (double nota: notas){
        if (nota> media) {
            acima++;
           

        }
    }
 return acima;
}

        }             

    
    
