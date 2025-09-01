package objetos;

public abstract class Conta {
    private String agencia;
    private String numero;
    private double saldo;

    public Conta(String agencia, String numero) {
        this.agencia = agencia;
        this.numero = numero;
        this.saldo = 0.0;
    }

    public String getAgencia() { return agencia; }
    public String getNumero() { return numero; }
    public double getSaldo() { return saldo; }

    public void setAgencia(String agencia) { this.agencia = agencia; }
    public void setNumero(String numero) { this.numero = numero; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public abstract void gravar();
    public abstract void editar();
    public abstract void excluir();
    public abstract void cancelar();
}