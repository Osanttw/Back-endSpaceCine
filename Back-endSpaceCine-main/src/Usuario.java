import enums.Genero;

import java.time.LocalDate;

public class Usuario {
    public String nome;
    public String cpf;
    public Genero genero;
    public String nomeSocial;
    public LocalDate dataNascimento;
    public String email;
    public String telefone;
    public String endereco;
    public String senha;

    public Usuario(String nome, String cpf, String genero, String nomeSocial,
                   String dataNascimento, String email, String telefone,
                   String endereco, String senha) {
        this.nome = nome;
        this.cpf = cpf;
        this.nomeSocial = nomeSocial;
        this.email = email;
        this.telefone = telefone;
        this.endereco = endereco;
        this.senha = senha;
    }
    private String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    private String getCpf() {
        return cpf;
    }

    private void setCpf(String cpf) {
        this.cpf = cpf;
    }

    private Genero getGenero() {
        return genero;
    }

    private void setGenero(Genero genero) {
        this.genero = genero;
    }

    private String getNomeSocial() {
        return nomeSocial;
    }

    private void setNomeSocial(String nomeSocial) {
        this.nomeSocial = nomeSocial;
    }

    private LocalDate getDataNascimento() {
        return dataNascimento;
    }

    private void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    private String getEmail() {
        return email;
    }

    private void setEmail(String email) {
        this.email = email;
    }

    private String getTelefone() {
        return telefone;
    }

    private void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    private String getEndereco() {
        return endereco;
    }

    private void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    private String getSenha() {
        return senha;
    }

    private void setSenha(String senha) {
        this.senha = senha;
    }
}