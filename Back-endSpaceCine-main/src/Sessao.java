public class Sessao {

    private String informacoesDosIngressos; // ex: "Inteira R$30,00 / Meia R$15,00"
    private int numeroDaSala;
    private String horarios;                // ex: "14:00, 17:00, 20:00"
    private String local;                   // ex: "Cinema Shopping Center"
    private String dia;                     // formato "dd/mm/aaaa"
    private String tipoDeSessao;            // ex: "Dublado", "Legendado", "3D"

    private Sessao(String informacoesDosIngressos, int numeroDaSala, String horarios,
                  String local, String dia, String tipoDeSessao) {
        this.informacoesDosIngressos = informacoesDosIngressos;
        this.numeroDaSala = numeroDaSala;
        this.horarios = horarios;
        this.local = local;
        this.dia = dia;
        this.tipoDeSessao = tipoDeSessao;
    }
    private String getInformacoesDosIngressos() {
        return informacoesDosIngressos;
    }

    private void setInformacoesDosIngressos(String informacoesDosIngressos) {
        this.informacoesDosIngressos = informacoesDosIngressos;
    }

    private int getNumeroDaSala() {
        return numeroDaSala;
    }

    private void setNumeroDaSala(int numeroDaSala) {
        this.numeroDaSala = numeroDaSala;
    }

    private String getHorarios() {
        return horarios;
    }

    private void setHorarios(String horarios) {
        this.horarios = horarios;
    }

    private String getLocal() {
        return local;
    }

    private void setLocal(String local) {
        this.local = local;
    }

    private String getDia() {
        return dia;
    }

    private void setDia(String dia) {
        this.dia = dia;
    }

    private String getTipoDeSessao() {
        return tipoDeSessao;
    }

    private void setTipoDeSessao(String tipoDeSessao) {
        this.tipoDeSessao = tipoDeSessao;
    }
}