package sistema.entities;

public class Locacao {
    private long id;
    private double dataLocacao;
    private double dataDevolucao;
    private double valorTotal;
    private boolean ativa;
    private  double valorDaLocacao;
    private Cliente cliente;

    public Locacao(double dataLocacao, double dataDevolucao, double valorDaLocacao) {
        this.dataLocacao = dataLocacao;
        this.dataDevolucao = dataDevolucao;
        this.valorDaLocacao = valorDaLocacao;
    }

    public double getDataLocacao() {
        return dataLocacao;
    }

    public void setDataLocacao(double dataLocacao) {
        this.dataLocacao = dataLocacao;
    }

    public double getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(double dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public double getValorDaLocacao() {
        return valorDaLocacao;
    }

    public double calculoValor() {
        valorTotal = getDataDevolucao() - getDataLocacao();
        return getValorTotal() + getValorDaLocacao();
    }
}
