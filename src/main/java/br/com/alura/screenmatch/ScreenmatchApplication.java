package br.com.alura.screenmatch;

import br.com.alura.screenmatch.model.DadosSerie;
import br.com.alura.screenmatch.service.ConsumoApi;
import br.com.alura.screenmatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
			var consumoApi = new ConsumoApi();

			// Consumindo dados da série "Gilmore Girls"
			var json = consumoApi.obterDados("http://www.omdbapi.com/?t=Gilmore+Girls&apikey=xxxxxx");
//			System.out.println(json);
//
//			// Consumindo dados da API que retorna uma imagem de café
//			json = consumoApi.obterDados("https://coffee.alexflipnote.dev/random.json");
			System.out.println(json);
			ConverteDados conversor = new ConverteDados();
			DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
			System.out.println(dados);
		}
	}

