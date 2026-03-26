import java.util.Scanner;

public class atv03 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe valor A: ");
        int valorA = scanner.nextInt();

        System.out.println("Informe valor B: ");
        int valorB = scanner.nextInt();

        System.out.println("Informe o valor C: ");
        int valorC = scanner.nextInt();

        
        if(valorA == 0 && valorB == 0 && valorC != 0) {
            System.out.println("Coeficientes informados incorretamente !\nTente novamente\n");

            System.out.println("Informe valor A: ");
         valorA = scanner.nextInt();

        System.out.println("Informe valor B: ");
         valorB = scanner.nextInt();

        System.out.println("Informe o valor C: ");
         valorC = scanner.nextInt();
            
        }
         else if(valorA == 0 && valorB != 0){
            System.out.println("\nEssa é uma equação de primeiro grau");
             double raiz = -valorC / valorB;
             System.out.println("\nRaiz real: "+raiz);
         }

           else {
            double delta = (valorB * valorB) - (4 * valorA * valorC);
           


           if(delta < 0){
            System.out.println("Esta equação não possui raízes reais");

           }
            else if (delta == 0) {
                double raiz = -valorB / (2 * valorA);
                System.out.println("Esta equação possui duas raízes reais iguais.");
                System.out.println("Raiz: " + raiz);
    }

            else {
                double raiz1 = (-valorB + Math.sqrt(delta)) / (2 * valorA);
                double raiz2 = (-valorB - Math.sqrt(delta)) / (2 * valorA);

                System.out.println("Esta equação possui duas raízes reais diferentes.");
                System.out.println("Raiz 1: " + raiz1);
                System.out.println("Raiz 2: " + raiz2);
            }

}
    }
}