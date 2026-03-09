import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);      

        int ano;
       
        System.out.print("\n Insira um ano e descubra se o mesmo é um ano bissexto");
        ano = leia.nextInt();
;

        if((ano % 400 == 0) || ((ano % 4 == 0) && (ano % 100 != 0))) {
            System.out.println(ano + " é um ano bissexto.");
            
        } else {
            System.out.println(ano + " não é um ano bissexto.");


    }
}

}
