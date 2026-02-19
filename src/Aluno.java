import java.util.Scanner;

public class Aluno {

     String nome;
     String curso;
     int rm;
     double nota1;
     double nota2;


     public double media(){
       return (nota1+nota2)/2;
     }

     public String situacao(){
         if (media() >= 6){
            return "Aprovado";
         } if (media() >= 4) {
             return "Exame";
         }
            return "Reprovado";
     }


}
