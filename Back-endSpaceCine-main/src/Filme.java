import enums.GeneroFilme;

import java.time.LocalDate;

public class Filme {

    private   int id;
    private String nome;
    private GeneroFilme genero;
    private String duracao;
    private String sinopse;
    private String distribuidora;
    private LocalDate dataEstreia;      // formato "dd/mm/aaaa"
    private String elencoEEquipe;// ex: "Fulano, Ciclano, Beltrano"
    private String idioma;

    private Filme(String nome, String genero, String duracao, String idioma,
                 String sinopse, String distribuidora, String dataEstreia,
                 String elencoEEquipe) {
        this.nome = nome;
        this.duracao = duracao;
        this.idioma = idioma;
        this.sinopse = sinopse;
        this.distribuidora = distribuidora;
        this.elencoEEquipe = elencoEEquipe;
    }

    private int getId() {
        return id;
    }

    private void setId(int id) {
        this.id = id;
    }

    private String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    private GeneroFilme getGenero() {
        return genero;
    }

    private void setGenero(GeneroFilme genero) {
        this.genero = genero;
    }

    private String getDuracao() {
        return duracao;
    }

    private void setDuracao(String duracao) {
        this.duracao = duracao;
    }

    private String getSinopse() {
        return sinopse;
    }

    private void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    private String getDistribuidora() {
        return distribuidora;
    }

    private void setDistribuidora(String distribuidora) {
        this.distribuidora = distribuidora;
    }

    private LocalDate getDataEstreia() {
        return dataEstreia;
    }

    private void setDataEstreia(LocalDate dataEstreia) {
        this.dataEstreia = dataEstreia;
    }

    private String getElencoEEquipe() {
        return elencoEEquipe;
    }

    private void setElencoEEquipe(String elencoEEquipe) {
        this.elencoEEquipe = elencoEEquipe;
    }

    private String getIdioma() {
        return idioma;
    }

    private void setIdioma(String idioma) {
        this.idioma = idioma;
    }
}
