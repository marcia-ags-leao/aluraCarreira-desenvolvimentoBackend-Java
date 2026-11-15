package br.com.magsl.screnmatch;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScrenmatchApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(ScrenmatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// throw new UnsupportedOperationException("Unimplemented method 'run'");
		System.out.println("***********************************************");
		System.out.println("First Spring Project without Web!");
	}

}
