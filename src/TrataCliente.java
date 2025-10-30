// java
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TrataCliente implements Runnable {
    private Socket socket;

    public TrataCliente(Socket socket){
        this.socket = socket;
    }

    @Override
    public void run() {
        String msg;

        try (BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter saida = new PrintWriter(socket.getOutputStream(), true)) {

            while ((msg = entrada.readLine()) != null && !msg.equals("sair")) {
                System.out.println("Mensagem Recebida: " + msg);
                saida.println("Resposta do servidor: " + msg);
            }

        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            try {
                if (socket != null && !socket.isClosed()) socket.close();
            } catch (IOException ignored) {}
        }
    }
}