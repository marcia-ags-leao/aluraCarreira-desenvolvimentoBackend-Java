package br.com.magsl.screnmatch;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import br.com.magsl.screnmatch.services.ConsumoAPI;

@SpringBootApplication
public class ScrenmatchApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(ScrenmatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		ConsumoAPI consumoAPI = new ConsumoAPI();

		String json = consumoAPI.obterDados("https://www.omdbapi.com/?t=supernatural&plot=full&apikey=79502377");
		System.out.println(json);
	}

}
