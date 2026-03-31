import java.util.Scanner;

public class MediaFinal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double $compra, desconto, $final;

        System.out.print("Digite o valor total da sua compra: ");
        $compra = entrada.nextDouble();

        if ($compra >= 1000){
            desconto = 0.15;
            $final = $compra - ($compra * desconto);
            desconto = $compra * desconto;
            System.out.println("Você ganhou 15% de desconto! \nDesconto: R$"+desconto);
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
            System.out.println("Valor final da compra --> R$"+$final);
            System.out.println("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");
        }
        else if ($compra < 1000){
            desconto = 0.08;
            $final = $compra - ($compra * desconto);
            desconto = $compra * desconto;
            System.out.println("Você ganhou 8% de desconto! \nDesconto: R$"+desconto);
            System.out.println("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");
            System.out.println("Valor final da compra --> R$"+$final);
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        }

    }
}
