import java.util.ArrayList;
public class MediaNotas{
    public static void main ( String[]args) {
        ArrayList<Double> notas = new ArrayList<>();
        notas.add(7.0);
        notas.add(8.0);
        notas.add(5.0);
        notas.add(9.0);
        notas.add(6.0); 
        double soma = 0;
        for ( double nota : notas) {
            soma += nota;
            
        } 
        double media = soma/notas.size();
        System .out.print("Media: "+ media);
        int acima = 0;
        for (double nota : notas) {
            if
            (nota > media){
                acima++;
                
            }
        }System.out.print("Acima da media:"+ acima);

        double maior = notas.get(0);
        for(double nota: notas){ 
            if (nota> maior) {
                maior = nota;

            } 

        }
            System.out.print("Maior nota : "+ maior);

        }
    } 
    
