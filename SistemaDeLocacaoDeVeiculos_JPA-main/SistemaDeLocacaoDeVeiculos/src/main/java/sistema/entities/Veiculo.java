package sistema.entities;

import jakarta.persistence.*;

@Entity
public class Veiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, length = 100, name = "Modelo")
    protected String modeloCarro;

    @Column(nullable = false, length = 17, name = "Codigo de Chassi")
    protected String codigoDeChassi;

    @Column(nullable = false, length = 1000, name = "Valor")
    protected double valorDaLocacao;

    public Veiculo() {
    }

    public Veiculo(String modeloCarro, String codigoDeChassi, double valorDaLocacao) {
        setModeloCarro(modeloCarro);
        setCodigoDeChassi(codigoDeChassi);
        this.valorDaLocacao = valorDaLocacao;
    }

    public String getModeloCarro() {
        return modeloCarro;
    }

    public void setModeloCarro(String modeloCarro) {
        this.modeloCarro = modeloCarro.trim();
    }

    public String getCodigoDeChassi() {
        return codigoDeChassi;
    }

    public void setCodigoDeChassi(String codigoDeChassi) {
        this.codigoDeChassi = codigoDeChassi.trim();
    }

    public double getValorDaLocacao() {
        return valorDaLocacao;
    }

    public void setValorDaLocacao(Double valorDaLocacao) {
        this.valorDaLocacao = valorDaLocacao;
    }

    @Override
    public String toString() {
        return "\n Modelo do Carro: " + getModeloCarro() + "\n Codigo de Chassi: " + getCodigoDeChassi() + "\n Valor: " + getValorDaLocacao();
    }
}
