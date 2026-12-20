package br.com.magsl.screenmatch.models;

// Jackson é uma excelente ferramenta para desserialização de dados.
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Serie(@JsonAlias("Title") String title, 
                    @JsonAlias("imdbRating") String rating,
                    @JsonAlias("totalSeasons") Integer totalSeasons) {
}
