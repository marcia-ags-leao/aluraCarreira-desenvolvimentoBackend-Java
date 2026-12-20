package br.com.magsl.screenmatch;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import br.com.magsl.screenmatch.models.Serie;
import br.com.magsl.screenmatch.services.ConsumoAPI;
import br.com.magsl.screenmatch.services.DataConverter;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		ConsumoAPI consumoAPI = new ConsumoAPI();

		String json = consumoAPI.obterDados("https://www.omdbapi.com/?t=supernatural&apikey=79502377");
		System.out.println("");
		System.out.println(json);
		
		DataConverter converter = new DataConverter();
		System.out.println("");
		System.out.println("Dados da série: " + converter.getData(json, Serie.class));

	}

}
