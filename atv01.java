import java.util.Scanner;

public class atv01 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Informe o primeiro numero: ");
        int num1 = scanner.nextInt();

        System.out.println("Segundo numero: ");
        int num2 = scanner.nextInt();
    
        System.out.println("Terceiro numero: ");
        int num3 = scanner.nextInt();

        if(num1 > num2 && num1 > num3){
            System.out.println("Maior: "+num1);

        }

        else if(num2 > num1 && num2 > num3){
            System.out.println("Maior: "+num2);
        }

        else{
            System.out.println("Maior: " +num3);
        }
    
    }
}
