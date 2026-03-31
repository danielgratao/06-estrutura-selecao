import java.lang.reflect.GenericDeclaration;
import java.util.Scanner;

public class Estrutura {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double nota1, nota2, media;

        System.out.print("Para calcular a média semestral, insira suas duas maiores notas. \nPrimeira nota --> ");
        nota1 = entrada.nextDouble();

        System.out.print("Agora insira a segunda nota --> ");
        nota2 = entrada.nextDouble();

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>");

        media = (nota1 + nota2) / 2;

        System.out.println("Média semestral --> "+media);
        System.out.println("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");

        if (media >= 6){
            System.out.println("Parabéns, você foi aprovado");
        }
        else if (media < 6){
            System.out.println("Infelizmente você foi reprovado.");

        }

        }
}