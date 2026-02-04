import java.util.Scanner;

public class Area{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int opc;
        char salida = 'n';
        float base, altura, area, lado, baseMayor, baseMenor;


        do{
            System.out.println("------MENU AREAS------");
            System.out.println("1._TRIANGULO");
            System.out.println("2._CUADRADO");
            System.out.println("3._TRAPECIO");
            opc = sc.nextInt();

            switch(opc){
                case 1:
                     System.out.println("--------TRIANGULO-------");
                     System.out.println("¿CUANTO MIDE SU BASE? ");
                     base = sc.nextFloat();
                     System.out.println("¿CUANTO MIDE SU ALTURA? ");
                     altura = sc.nextFloat();
                     area = (base*altura)/2;
                    System.out.println("TU AREA ES: "+area);
                break;

                 case 2:
                    System.out.println("--------CUADRADO-------");
                     System.out.println("¿CUANTO MIDE SU LADO? ");
                     lado = sc.nextFloat();
                     area = (lado*lado);
                    System.out.println("TU AREA ES: "+area);
                break;

                case 3:
                     System.out.println("--------TRAPECIO-------");
                     System.out.println("¿CUANTO MIDE SU BASE MAYOR? ");
                     baseMayor = sc.nextFloat();
                     System.out.println("¿CUANTO MIDE SU BASE MENOR? ");
                     baseMenor = sc.nextFloat();
                     System.out.println("¿CUANTO MIDE SU ALTURA? ");
                     altura = sc.nextFloat();
                     area = ((baseMayor+baseMenor)*altura)/2;
                    System.out.println("TU AREA ES: "+area);
                break;

                default:System.out.println("Opcion no valida");
            }
           
            System.out.println("TERMINA CON (s), SINO PULSA CUALQUIER LETRA: ");
            salida = sc.next().charAt(0);


        }while(salida != 's');
        System.out.println("----ADIOS----");

    }
}