import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client{
  
    public static void main(String[] args) {

      try{
        Socket clientSocket = new Socket("localhost", 5000);
        System.out.println("Cliente conectado ao servidor localhost na porta 5000!");
        Scanner entrada = new Scanner(System.in);
        
        
        String mensagem;
         do {
           PrintStream saida = new PrintStream(clientSocket.getOutputStream());
           System.out.println("Digite a mensagem (ou sair para finalizar)");
           mensagem = entrada.nextLine();
           saida.println(mensagem);
         } while (!mensagem.equalsIgnoreCase("sair"));

        System.out.println("Conexão Finalizada!");

        
      entrada.close();
      clientSocket.close();

      } catch (IOException e){
         e.printStackTrace();
         
    } 
  } 
}