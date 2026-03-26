import java.util.Scanner;

public class atv04 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        double num1,r,perimetro,area,volume ;
        double pi = 3.141592;
         
        System.out.println("\ninforme um valor de raio e depois escolha uma das alternatvas:\n ");

        System.out.println("Informe o valor do raio: ");
        r = scanner.nextDouble();


        System.out.println("\n1- Perimetro do circulo\n2- Area do circulo\n3- Volume da esfera\n");
        System.out.println("escolha uma opção: ");
         int op = scanner.nextInt();
        
        switch (op) {
            case 1:

             perimetro = r * pi * 2;

             System.out.println("Primetro: "+perimetro);
                
                break;

            case 2:

            area = (r * r) * pi;

            System.out.println("Area: "+area);

            break;

            case 3:

            volume = (4/3) * pi *(r * r *r);
            System.out.println("Volume da esfera: "+volume);
        
            break;

            default:
                System.out.println("Erro: código da operação inválido");
                break;
        }


    }
}