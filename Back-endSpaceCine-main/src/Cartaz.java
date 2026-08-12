public class Cartaz {

    private String titulo;
    private String imagem;                  // ex: "interestelar_poster.jpg"
    private String classificacaoIndicativa; // ex: "Livre", "12 anos", "16 anos"
    private String dataDeEstreia;           // formato "dd/mm/aaaa"
    private String genero;
    private String duracao;                 // ex: "2h49min"

    private Cartaz(String titulo, String imagem, String classificacaoIndicativa,
                  String dataDeEstreia, String genero, String duracao) {
        this.titulo = titulo;
        this.imagem = imagem;
        this.classificacaoIndicativa = classificacaoIndicativa;
        this.dataDeEstreia = dataDeEstreia;
        this.genero = genero;
        this.duracao = duracao;
    }

    private String getTitulo() {
        return titulo;
    }

    private void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    private String getImagem() {
        return imagem;
    }

    private void setImagem(String imagem) {
        this.imagem = imagem;
    }

    private String getClassificacaoIndicativa() {
        return classificacaoIndicativa;
    }

    private void setClassificacaoIndicativa(String classificacaoIndicativa) {
        this.classificacaoIndicativa = classificacaoIndicativa;
    }

    private String getDataDeEstreia() {
        return dataDeEstreia;
    }

    private void setDataDeEstreia(String dataDeEstreia) {
        this.dataDeEstreia = dataDeEstreia;
    }

    private String getGenero() {
        return genero;
    }

    private void setGenero(String genero) {
        this.genero = genero;
    }

    private String getDuracao() {
        return duracao;
    }

    private void setDuracao(String duracao) {
        this.duracao = duracao;
    }
}




