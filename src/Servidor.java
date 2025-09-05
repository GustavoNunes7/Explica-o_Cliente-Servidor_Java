import java.net.*; //Pacote para conectar na WEB
import java.io.*; // Entrada e saida de dados
import java.sql.SQLOutput;


public class Servidor {

    public static void main(String[] args) throws IOException { //........
        //Liberar a porta de conexão
        ServerSocket servidor = new ServerSocket(12345); //não pode 8080); //O nome não pode se igual a classe
        System.out.println("Serivdor aguardando....");


            //Aceitar Conexão
            Socket socket = servidor.accept(); //O nome não pode se igual a classe

            //Escreve no Buffer de entrada
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream())); //Ler texto de um fluxo de entrada de caracteres


            //Escreve no Buffer de saída
            PrintWriter out = new PrintWriter(socket.getOutputStream()); //Permite escrever dados formatados (texto) em um fluxo de saída


        String mensagem;
        while ((mensagem = in.readLine()) != null) {
            System.out.println("Cliente: " + mensagem);
            out.println("Recebi sua mensagem"); //Escreve buffer de saída
        }
        socket.close(); //Encerrando

    }
}