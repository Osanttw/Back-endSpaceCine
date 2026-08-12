public class Sala {

    private int assentos;             // quantidade total de assentos
    private String informacoesDaSala; // ex: "Sala 3, proximo ao segundo andar"
    private String tipoDeSala;        // ex: "3D", "IMAX", "Padrao"

    private Sala(int assentos, String informacoesDaSala, String tipoDeSala) {
        this.assentos = assentos;
        this.informacoesDaSala = informacoesDaSala;
        this.tipoDeSala = tipoDeSala;
    }

    private int getAssentos() {
        return assentos;
    }

    private void setAssentos(int assentos) {
        this.assentos = assentos;
    }

    private String getInformacoesDaSala() {
        return informacoesDaSala;
    }

    private void setInformacoesDaSala(String informacoesDaSala) {
        this.informacoesDaSala = informacoesDaSala;
    }

    private String getTipoDeSala() {
        return tipoDeSala;
    }

    private void setTipoDeSala(String tipoDeSala) {
        this.tipoDeSala = tipoDeSala;
    }
}

