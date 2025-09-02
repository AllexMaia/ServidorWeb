/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Principal;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;
public class MensagemSimples implements HttpHandler {
 @Override
 public void handle(HttpExchange request) throws IOException {

 String resposta = "<b>Servidor HTTP do  Allex  Simples </b>";

 request.sendResponseHeaders(200, resposta.length());
 OutputStream corpo = request.getResponseBody();
 corpo.write(resposta.getBytes());
 corpo.close();
 }
}
