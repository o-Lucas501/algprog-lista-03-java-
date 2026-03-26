import java.util.Scanner;

public class atv02 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

    int salgado = 7,suco = 3,doce = 6,nota,troco;

    System.out.println("\nSo aceita notas de R$ 50,00, R$ 20,00, R$ 10,00, R$ 5,00, R$ 2,00 e R$ 1,00");
    System.out.println("Valor inserido na maquina:");
    nota = scanner.nextInt();
    while(nota != 50 && nota != 20 && nota != 10 && nota != 5 && nota != 2 && nota != 1 ){
        
        System.out.println("Valor não lido pela maquina \nTente novamente: ");
        nota = scanner.nextInt();
    }
    
    System.out.println("\nMenu\n1- Salgadinhos(7,00)\n2-suco(3,00)\n3- Doce(6,00)");
    int op = scanner.nextInt();

    switch (op) {
        case 1:

        if(salgado <= nota){
            
            troco = nota - salgado;
            System.out.println("Troco: "+troco);
        }
        else{
            System.out.println("\nValor insuficiente");
        }
            
            break;
        
            case 2:
            
            if(suco <= nota){
            
            troco = nota - suco;
                System.out.println("Troco: "+troco);

            }

            else{
                System.out.println("valor insuficiente");
            }
           
           break;
           
           case 3:
             if(doce <= nota){
            
            troco = nota - doce;
            System.out.println("Troco: "+troco);
        }
        else{
            System.out.println("\nValor insuficiente");
        }

        default:
            break;
    }
}
}