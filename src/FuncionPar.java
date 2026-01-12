import java.util.Scanner;

public class FuncionPar {


    static boolean esPar(int num){
        return (num % 2 == 0)? true:false;
    }
    public static void main(String[] args) {
        var consola = new Scanner(System.in);
        System.out.print("Proporciona un valor numerico: ");
        var numero = Integer.parseInt(consola.nextLine());

        System.out.println("Numero par? " + esPar(numero));
    }
}
