public class Avaliacao {

    private Usuario usuario;       // quem fez a avaliacao (usa a classe Usuario ja existente)
    private int estrelas;          // ex: de 1 a 5
    private String resenhaCritica;
    private String dataDaResenha;  // formato "dd/mm/aaaa"

    private Avaliacao(Usuario usuario, int estrelas, String resenhaCritica, String dataDaResenha) {
        this.usuario = usuario;
        this.estrelas = estrelas;
        this.resenhaCritica = resenhaCritica;
        this.dataDaResenha = dataDaResenha;
    }
    private Usuario getUsuario() {
        return usuario;
    }

    private void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    private int getEstrelas() {
        return estrelas;
    }

    private void setEstrelas(int estrelas) {
        this.estrelas = estrelas;
    }

    private String getResenhaCritica() {
        return resenhaCritica;
    }

    private void setResenhaCritica(String resenhaCritica) {
        this.resenhaCritica = resenhaCritica;
    }

    private String getDataDaResenha() {
        return dataDaResenha;
    }

    private void setDataDaResenha(String dataDaResenha) {
        this.dataDaResenha = dataDaResenha;
    }
}





