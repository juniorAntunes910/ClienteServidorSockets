import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente1 {
    public static void main(String[] args) {
        try{
            Socket socket = new Socket("localhost", 8080);
            System.out.println("Cliente Conectado");

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter saida = new PrintWriter(socket.getOutputStream(), true);
            Scanner teclado = new Scanner(System.in);
            String mensagem = "";

            do {
                System.out.println("Insira a sua mensagem: ");
                mensagem = teclado.nextLine();

                saida.println(mensagem);

                String resposta = entrada.readLine();
                System.out.println("Resposta do servidor: " + resposta);
            }while(!mensagem.equals("sair"));

            teclado.close();
            entrada.close();
            saida.close();
            socket.close();

        }catch (Exception e){
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
