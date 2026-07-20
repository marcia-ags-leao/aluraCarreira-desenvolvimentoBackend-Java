package principal;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.Scanner;

import com.google.gson.*;

import modelos.Titulo;
import modelos.TituloOmdb;

public class App {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		Scanner entrada = new Scanner(System.in);
		System.out.println("Digite um filme para busca: ");
		String filmeInformado = entrada.nextLine();
		// System.out.println("Informe sua chave: ");
		// String chave = entrada.nextLine();
		
		String endereco = "https://www.omdbapi.com/?t=" + filmeInformado + "&apikey=" + "79502377";
		
		// Início de uma configuração usando bibliotecas nativas do Java para estabelecer uma conexao e consumir dados de uma API.
		HttpClient client = HttpClient.newHttpClient();

		HttpRequest request = HttpRequest.newBuilder()
		      .uri(URI.create(endereco))
		      .build();
		
		HttpResponse<String> response = client
				  .send(request, BodyHandlers.ofString());
		
		String jsonAsString = response.body();
		System.out.println(jsonAsString);

		Gson gson = new GsonBuilder()
				.setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
				.create();
//		Titulo meuTitulo = gson.fromJson(json, Titulo.class);
//		System.out.println(meuTitulo.toString());
		TituloOmdb meuTituloOmdb = gson.fromJson(jsonAsString, TituloOmdb.class);
		System.out.println(meuTituloOmdb);
		Titulo meuTitulo = new Titulo(meuTituloOmdb);
		System.out.println(meuTitulo);

		entrada.close();
	}

}
