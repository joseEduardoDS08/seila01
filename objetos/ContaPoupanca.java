package objetos;

public class ContaPoupanca extends Conta {
    public ContaPoupanca(String agencia, String numero) {
        super(agencia, numero);
    }

    @Override
    public void gravar() {
        System.out.println("Conta Poupança gravada: " + getNumero());
    }

    @Override
    public void editar() {
        System.out.println("Conta Poupança editada: " + getNumero());
    }

    @Override
    public void excluir() {
        System.out.println("Conta Poupança excluída: " + getNumero());
    }

    @Override
    public void cancelar() {
        System.out.println("Operação cancelada para Conta Poupança: " + getNumero());
    }
}
