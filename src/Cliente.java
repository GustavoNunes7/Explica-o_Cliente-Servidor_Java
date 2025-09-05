import java.net.*; //Pacote para conectar na WEB
import java.io.*; // Entrada e saida de dados
import java.sql.SQLOutput;


public class Cliente {
    public static void main(String[] args) throws IOException {

        //Aceitar Conexão              //Ip e a porta do Servidor
        Socket socket = new Socket("10.106.208.27",12345);


        //Escreve no Buffer de entrada
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream())); //Ler texto de um fluxo de entrada de caracteres


        //Escreve no Buffer de saída
        PrintWriter out = new PrintWriter(socket.getOutputStream() ,true); //Permite escrever dados formatados (texto) em um fluxo de saída


        //Captura teclado
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));

        String mensagem;

        while(true) {
            System.out.print("Digite a mensagem: ");
            mensagem = teclado.readLine(); //pega a mensagem do teclado
            out.println(mensagem); //envia ao servidor-


            String resposta = in.readLine(); //resposta do servidor
            System.out.println("Servidor: " + resposta);

            //socket.close(); //Encerrando a Conexão com o Servidor
        }

    }
}





