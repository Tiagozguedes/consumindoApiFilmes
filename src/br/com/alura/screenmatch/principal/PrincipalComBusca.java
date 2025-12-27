package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.excessao.ErroDeConversaoDeAno;
import br.com.alura.screenmatch.modelos.Titulo;
import br.com.alura.screenmatch.modelos.TituloOMDB;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalComBusca {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner leitura = new Scanner(System.in);
        String busca = "";
        List<Titulo> titulos = new ArrayList<>();
        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                .setPrettyPrinting() //Faz com que o json seja convertido de forma que facilite  a leitura
                .create(); //Aqui vamos colocar o nosso json em uper camel case para não ter conflito com as variáveis

        while (!busca.equalsIgnoreCase("sair")) { //equalsIgnoreCase compara Strings - !diferente
            System.out.println("Digite o nome do filme para busca: ");
            busca = leitura.nextLine();

            if(busca.equalsIgnoreCase("sair")) {
                break;
            }

            try {
                String endereco = "https://www.omdbapi.com/?i=t" + busca.replace(" ", "+") + "&apikey=46bd6296";

                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(endereco)) // A URL que é montada em endereço é colocada aqui
                        .build();

                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());
                String json = response.body(); //Todo response body vem em json, por isso eu coloco ele dentro de uma variável só

                // CÓDIGO DE EXEMPLO DA DOCUMENTAÇÃO GSON


                //Titulo meuTitulo = gson.fromJson(json, Titulo.class);
                TituloOMDB meuTituloOMDB = gson.fromJson(json, TituloOMDB.class); //Json vem com retorna as letras minúsculas por padrão
                System.out.println(meuTituloOMDB);

                //se existir qualquer erro com o número. Ele será sinalizado
                Titulo meuTitulo = new Titulo(meuTituloOMDB);
                System.out.println("Titulo já convertido");
                System.out.println(meuTitulo);

                titulos.add(meuTitulo);

            } catch (NumberFormatException e) {
                System.out.println("Aconteceu um erro: ");
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Algum erro de argumento na busca, verifique o endereço");
            } catch (ErroDeConversaoDeAno e) {
                System.out.println(e.getMessage());
            }

            FileWriter escrita = new FileWriter("filmes.json");
            escrita.write(gson.toJson(titulos));
            escrita.close();
            System.out.println("O programa finalizou corretamente!");

        }
    }
}
