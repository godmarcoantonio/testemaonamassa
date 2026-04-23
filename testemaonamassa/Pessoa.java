import java.time.LocalDate;	//classe LocalDate dentro do pacote java.time como pedido para dataNascimento

//1 Classe Pessoa com os atributos: nome (String) e data nascimento (LocalDate).
public class Pessoa {
    //dois atributos da classe Pessoa nome e dataNascimento dos tipos pedidos
    private String nome;
    private LocalDate dataNascimento;
    
    //construtor da classe inicializando os valores dos atributos
    public Pessoa(String nome, LocalDate dataNascimento) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
    }

    // Getters para pegar os valores dos atributos
    public String getNome() { return nome; }
    public LocalDate getDataNascimento() { return dataNascimento; }
}