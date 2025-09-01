package objetos;

public class ContaCorrente extends Conta {
    public ContaCorrente(String agencia, String numero) {
        super(agencia, numero);
    }

    @Override
    public void gravar() {
        System.out.println("Conta Corrente gravada: " + getNumero());
    }

    @Override
    public void editar() {
        System.out.println("Conta Corrente editada: " + getNumero());
    }

    @Override
    public void excluir() {
        System.out.println("Conta Corrente excluída: " + getNumero());
    }

    @Override
    public void cancelar() {
        System.out.println("Operação cancelada para Conta Corrente: " + getNumero());
    }
}
