import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        try{
            ServerSocket server = new ServerSocket(8080);
            System.out.println("Esperando Conexão Porta: 8080");

            while(true){
                Socket cliente = server.accept();
                System.out.println("Novo cliente conectado no servidor " + cliente.getInetAddress());
                Thread t = new Thread(new TrataCliente(cliente));
                t.start();
            }
        }catch (Exception e){
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
