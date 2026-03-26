import java.util.Scanner;;

public class atv05 {
     public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        double num1,num2;
        char operador;

        System.out.println("Informe o primeiro numero: ");
        num1 = scanner.nextDouble();

        System.out.println("Informe o segundo valor: ");
        num2 = scanner.nextDouble();

        System.out.println("\nEscolha um operador: ");
        System.out.println("+ , - , * , /, ^ ");
        operador = scanner.next().charAt(0);

        
        switch (operador) {
            case '+':

                double conta = num1 + num2;

                System.out.println("Resultado dam soma: "+conta);
                
                break;

                case '-':
                    conta = num1 - num2;

                    System.out.println("Resultado da subtração: "+conta);
                break;

                case '*':
                conta = num1 * num2;
                
                System.out.println("Resultado da multiplicação: "+conta);

                break;

                case '/':
                    conta = num1 / num2;
                    
                    System.out.println("resultado da subtração: "+conta);
                break;
                case '^':
                    conta = Math.pow(num1, num2);

                    System.out.println("resultado da potencia: "+conta);
                break;
            default:
                System.out.println("Erro: símbolo da operação inválido");
                break;
        }
}

}