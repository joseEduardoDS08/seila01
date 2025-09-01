package objetos;

public class Cliente extends Pessoa {
    public Cliente(String nome, String endereco, String telefone, String cpf) {
        super(nome, endereco, telefone, cpf);
    }

    @Override
    public void gravar() {
        if (getCpf() == null || getCpf().isEmpty()) {
            System.out.println("CPF obrigatório para gravar cliente.");
        } else {
            System.out.println("Cliente gravado com CPF: " + getCpf());
        }
    }
}
