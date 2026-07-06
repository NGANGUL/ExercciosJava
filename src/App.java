import java.io.PrintStream;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        System.setOut(new PrintStream(System.out, true, "UTF-8"));
        Scanner mostrar = new Scanner (System.in, "UTF-8");
        String nome;

        System.out.println("Entra com o seu nome :");
        nome = mostrar.nextLine();
        System.out.println("Digite a sua idade: ");
        int idade = mostrar.nextInt();
        
        System.out.println("Seja bem vindo: " + nome + " você tem " + idade + " anos."  );
        mostrar.close();
    }
}
