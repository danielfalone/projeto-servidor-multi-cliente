import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) {
       
       try{
       ServerSocket serverSocket = new ServerSocket(5000);  
       System.out.println("Servidor aguardando conexões...");  
       
       while(true){
        Socket clientSocket = serverSocket.accept();
        System.out.println("Cliente " + clientSocket.getRemoteSocketAddress() + " conectou");

        Thread clientThread = new Thread(new ClientHandler(clientSocket));
        clientThread.start();

       }

       } catch (IOException e){
         e.printStackTrace();
    }
  }
}
