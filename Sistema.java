
import java.util.Scanner;

public class Sistema {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("ingrese un numero: ");
        int number = scanner.nextInt();

        if (number % 2 == 0) {
            System.out.println(number + " es par.");
        } else {
            System.out.println(number + " es impar.");
        }
 

        scanner.close();

       
    }

    public static boolean validarUsuario(String usuario, String contrasena) {
        return "admin".equals(usuario) && "1234".equals(contrasena);
    }
}
