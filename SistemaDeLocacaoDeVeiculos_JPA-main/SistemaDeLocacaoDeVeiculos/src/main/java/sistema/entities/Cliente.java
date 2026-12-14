package sistema.entities;

import jakarta.persistence.*;

@Entity
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, length = 100, name = "Nome")
    protected String nome;

    @Column(nullable = false, unique = true, name = "CPF")
    protected String cpf;

    @Column(nullable = false, name = "Data de Nascimento")
    protected String dataDeNascimento;

    public Cliente() {
    }

    public Cliente(String nome, String cpf, String dataDeNascimento) {
        setNome(nome);
        setCpf(cpf);
        setDataDeNascimento(dataDeNascimento);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome.trim();
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf.trim();
    }

    public String getDataDeNascimento() {
        return dataDeNascimento;
    }

    public void setDataDeNascimento(String dataDeNascimento) {
        this.dataDeNascimento = dataDeNascimento.trim();
    }

    @Override
    public String toString() {
        return "\n Nome: " + getNome() + "\n CPF: " + getCpf() + "\n Data de Nascimento: " + getDataDeNascimento();
    }
}
