import java.math.BigDecimal;	//classe BigDecimal dentro do pacote java.math como pedido para salario
import java.time.LocalDate;	//classe LocalDate dentro do pacote java.time para dataNascimento

//2 Classe Funcionário que estenda a classe Pessoa, com os atributos: salário (BigDecimal) e função (String).
public class Funcionario extends Pessoa {
    //dois atributos da classe Funcionário salario e funcao
    private BigDecimal salario;
    private String funcao;
    
    //construtor da classe Funcionário inicializando os valores de seus dois atributos e os dois atributos herdados da classe Pessoa
    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);	//chama o construtor da classe Pessoa
        this.salario = salario;
        this.funcao = funcao;
    }

    // setters e getters ou acessors para pegar os valores de salario, função e setar o valor de salario
    public BigDecimal getSalario() { return salario; }
    public void setSalario(BigDecimal salario) { this.salario = salario; }
    public String getFuncao() { return funcao; }

    //sobreescrever o metodo toString para facilitar impressão nos formatos requeridos  
    @Override
    public String toString() {
        return String.format("Nome: %s | Data Nasc: %s | Salário: R$ %,.2f | Função: %s",
                getNome(),
                getDataNascimento().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                salario,
                funcao);
    }    
}