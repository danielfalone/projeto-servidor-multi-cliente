import java.io.*;
import java.net.*;

public class ClientHandler implements Runnable{
    
    private Socket clienteSocket;

    public ClientHandler(Socket socket) {
        this.clienteSocket = socket;
    }

    @Override
    public void run() {
        try{
          InputStreamReader inputReader = new InputStreamReader(clienteSocket.getInputStream());
          BufferedReader reader = new BufferedReader(inputReader);
          String mensagem;
          while ((mensagem = reader.readLine()) != null){
             if (mensagem.equalsIgnoreCase("sair")){
                break;
             }
             System.out.println("Mensagem recebida do cliente " + clienteSocket.getRemoteSocketAddress() 
             + ": " + mensagem);
          }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
