/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Principal;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
public class Principal {
 public static void main(String[] args) throws Exception {

 //Define a porta do servidor
 InetSocketAddress porta = new InetSocketAddress(8000);

 //Cria o servidor
 HttpServer server = HttpServer.create(porta, 0);
 //Cria os serviços
 server.createContext("/MensagemSimples", new MensagemSimples());
 //Liga o servidor
 server.setExecutor(null);
 server.start();
 System.out.println("Servidor web HTTP no ar, acesse o seguinte link:\n http://localhost:8000/MensagemSimples");
 }
}
