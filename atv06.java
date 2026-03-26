import java.util.Random;
import java.util.Scanner;

public class atv06 {
public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
       
        int num1,num2,num3;
        
        System.out.println("Primeiro numero: ");
        num1 = scanner.nextInt();

        System.out.println("Segundo numero: ");
        num2 = scanner.nextInt();
       
        num3 = random.nextInt(100);

        int conta = num3 % 2; 

        System.out.println("numero aleatorio: ");
        
        if(conta == 0){
            System.out.println("PAR "+num3);
        }
        else{
            System.out.println("IMPAR "+num3);
        }

        if( num3 > num1 && num3 > num2){
            System.out.println("Maior numero: "+num3);
            
        }

        else if(num1 > num2 && num3 < num1){
            System.out.println("Maior numero: "+num1);

        }
        else {
            System.out.println("Maior numero: "+num2);
        }
       


    
}

}