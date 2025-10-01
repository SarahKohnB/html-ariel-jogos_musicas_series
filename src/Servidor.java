import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.nio.charset.*;
import java.net.InetSocketAddress;

public class Servidor {

    public static void main(String[] args) throws Exception {

        //Escuta em todas as interfaces de rede
        //toda a sala vai poder acessar meu servidor
        //0.0.0.0 aceita todos
        //o 0 é para nao ter fila de espera
        HttpServer servidor = HttpServer.create(new InetSocketAddress("0.0.0.0", 8080), 0);

        //rotas fixas
        servidor.createContext("/", troca -> enviarResposta(troca, "Olá mundo"));
        servidor.createContext("/sobre", troca -> enviarResposta(troca, "<h1> Sobre </h1>"));
        servidor.createContext("/contato", troca -> enviarResposta(troca, "<h2> Contato </h2>"));
        servidor.createContext("/ajuda", troca -> enviarResposta(troca, "<h2> Ajuda </h2>"));
        servidor.createContext("/servicos", troca -> enviarResposta(troca, "<h2> Servicos </h2>"));
        servidor.createContext("/agradecimento", troca -> enviarResposta(troca, "<h2> Agradecimento </h2>"));

        //jogos musicas series
        servidor.createContext("/jogos", troca -> enviarResposta(troca, "<h1> Jogos Top Demais </h1> <ul> <li> five nights at freddy's </li> <li> the painscreek killings </li> <li> The Last Of Us </li></ul> <a href=\"/musicas\"> Músicas </a>\""));
        servidor.createContext("/musicas", troca -> enviarResposta(troca, "<h2> Músicas do SKZ Top demais </h2> <ul> <li> Ghost </li> <li> Ceremony </li> <li> Phoenix </li> </ul> <a href=\"/series\"> Séries </a>"));
        servidor.createContext("/series", troca -> enviarResposta(troca, "<h2> Séries que são Top Demais </h2> <ul> <li> Supernatural </li> <li> Alice in Bordeland </li> <li> Stranger Things </li></ul> <a href=\"/index\"> Página Inicial </a>\""));


        //rotas dinâmicas(enviar um valor pro servidor, depois ele envia uma resposta)
        servidor.createContext("/boasvindas", troca -> {
            String consulta = troca.getRequestURI().getQuery();
            String nome = consulta.replace("nome=", "");
            String resposta = "Seja Bem-Vindo " + nome;
            enviarResposta(troca, resposta);
        });

        servidor.createContext("/index", troca -> {
            String html = """
                    <!DOCTYPE html>
                           <html lang="en">
                           <head>
                               <meta charset="UTF-8">
                               <meta name="viewport" content="width=device-width, initial-scale=1.0">
                               <title>Aula com o Ariel </title>
                    
                               <style>
                                   h1{
                                       color:rgb(152, 8, 189);
                                       background-color: rgb(0, 0, 0);
                                   }
                                   body{
                                       background: linear-gradient(100deg, #721c72, #296e9c);
                                       text-align: center;
                                   }
                    
                                   .botao{
                                       display: inline-block;
                                       margin: 15px;
                                       padding: 20px;
                                       background-color: blueviolet;
                                       color: rgb(217, 225, 233);
                                       text-decoration: none;
                                       border-radius: 30px;
                                       box-shadow: 0 4px 10px rgba(0, 0, 0, 1);
                                   }
                                   .botao:hover{
                                       color:rgb(152, 8, 189);
                                       background-color: rgb(0, 0, 0);
                                   }
                               </style>
                    
                           </head>
                           <body>
                               <h1> OII, SITE OFICIAL DA SARAH</h1>
                               <a href="/jogos" class="botao"> Jogos </a>
                               <a href="/musicas" class="botao"> Músicas </a>
                               <a href="/series" class="botao"> Séries </a>
                           </body>
                           </html>
                    """;
                    enviarResposta(troca, html);
                });

        //iniciar o servidor/conexão
        servidor.start();


        //manter ele ativo, rodando sempre
        while (true){
            Thread.sleep(1000);
        }
   }

    public static void enviarResposta(com.sun.net.httpserver.HttpExchange troca, String resposta) throws java.io.IOException {
        byte[] bytes;
        bytes = resposta.getBytes(StandardCharsets.UTF_8);

        //a confirmação que deu certo a conexão e o tamanho da mensagem
        troca.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        troca.sendResponseHeaders(200, bytes.length);

        //envio para o cliente o resultado
        try(OutputStream  os = troca.getResponseBody()){
            os.write(bytes);
        }
    }
}