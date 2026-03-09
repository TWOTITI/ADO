import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);

        double valor,desconto,valorfinal;

        System.out.print("\n Insira o valor gasto: ");
        valor = leia.nextDouble();

        if (valor >= 300) {
            desconto = valor * 0.20;
            valorfinal =  valor - desconto;
            System.out.println("\n O valor final foi de: "+valorfinal);
            System.out.print("\n O valor descontado foi de: "+desconto);
            
            
        }else{
            desconto = valor * 0.15;
            valorfinal = valor - desconto;
            System.out.println("\n O valor final foi de: "+valorfinal);
            System.out.print("\n O valor descontado foi de: "+desconto);
            
        }

        
        
    }
}
