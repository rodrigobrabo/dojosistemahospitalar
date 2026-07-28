import java.util.ArrayList;
interface Implementar{
    default void cadastrar(Pessoa) {

    }


}
abstract class Pessoa {
    protected String nome;
    protected String cpf;
    protected int idade;
    protected String telefone;

    protected Pessoa(String nome, String cpf, Integer idade, String telefone){
        this.nome=nome;
        this.cpf=cpf;
        this.idade=idade;
        this.telefone=telefone;
    }

    protected void setCpf(String cpf){
        this.cpf=cpf;
    }

    protected void setIdade(int idade){
        this.idade=idade;
    }

    protected void setTelefone(int idade){
        this.idade=idade;
    }
}

class Paciente extends Pessoa{
    private int codigo;

    public Paciente(String nome, String cpf, Integer idade, String telefone, Integer codigo){
        super(nome, cpf, idade, telefone);
        this.codigo=codigo;
    }
    protected int getCodigo() {
        return codigo;
    }

    protected void setCodigo(int codigo) {
        this.codigo = codigo;
    }
}

