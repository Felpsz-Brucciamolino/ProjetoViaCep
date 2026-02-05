package ProjetoFinal;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import ProjetoFinal.Classes.Cep;
import ProjetoFinal.Classes.CepInvalidoException;
import ProjetoFinal.Classes.CepRecord;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class ProjetoViaCep {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner Leitura = new Scanner(System.in);
        var busca = "";

        List<Cep> lista = new ArrayList<>();

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        HttpClient client = HttpClient.newHttpClient();

        while (!busca.equalsIgnoreCase("sair")) {
            System.out.println("Qual é o cep procurado?");
            busca = Leitura.nextLine();
            if (busca.equalsIgnoreCase("sair")) {
                break;
            }

            try {
                String cepLimpo = busca.replace("-", "").trim();

                if (!cepLimpo.matches("\\d{8}")) {
                    throw new CepInvalidoException("CEP inválido: digite 8 números (ex: 01001000 ou 01001-000)");
                }

                String endereco = "http://viacep.com.br/ws/" + cepLimpo + "/json/";

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(endereco))
                        .GET()
                        .build();
                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());
                String json = response.body();
                System.out.println(json);

                CepRecord cepRecord = gson.fromJson(json, CepRecord.class);

                if (Boolean.TRUE.equals(cepRecord.erro())) {
                    throw new CepInvalidoException("CEP não encontrado no ViaCEP.");
                }

                Cep cep = new Cep(cepRecord);
                lista.add(cep);

                System.out.println("found it!!");



            } catch (CepInvalidoException e) {
                System.out.println(e.getMessage());
            } catch (IOException | InterruptedException e) {
                System.out.println("Erro de comunicação com o ViaCEP");
            }



        }

        try (FileWriter escrita = new FileWriter("Enderecos.json")) {
            escrita.write(gson.toJson(lista));
        }

        System.out.println("CEPs salvos na lista: " + lista.size());
        System.out.println("Adios!");
        Leitura.close();
    }
}