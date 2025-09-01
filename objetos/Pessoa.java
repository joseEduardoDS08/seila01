package objetos;

public class Pessoa {
    private String nome;
    private String endereco;
    private String telefone;
    private String cpf;

    public Pessoa(String nome, String endereco, String telefone, String cpf) {
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.cpf = cpf;
    }

    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }
    public String getTelefone() { return telefone; }
    public String getCpf() { return cpf; }

    public void setNome(String nome) { this.nome = nome; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public void gravar() {
        System.out.println("Pessoa gravada: " + nome);
    }

    public void editar() {
        System.out.println("Pessoa editada: " + nome);
    }

    public void excluir() {
        System.out.println("Pessoa excluída: " + nome);
    }

    public void cancelar() {
        System.out.println("Operação cancelada para: " + nome);
    }
}

