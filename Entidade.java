package aplicacao.sistemacontas;

public class Entidade {
    private Integer numerConta;
    private String nomeTitular;
    private Double saldo;
    private boolean ativa = true;

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void valorFinal(double valorSaque) {
        this.saldo -= valorSaque;

    }

    public Entidade(Integer numerConta, String nomeTitular, Double saldoInicial) {
        this.numerConta = numerConta;
        this.nomeTitular = nomeTitular;
        this.saldo = saldoInicial;
    }

    public Integer getNumeroConta() {
        return numerConta;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public Double getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        String ativo = ativa ? "Ativa" : "Bloqueada";
        return "" + numerConta + ", " + nomeTitular + ", " + String.format("%.2f", saldo) + ", " + ativo;
    }
}
