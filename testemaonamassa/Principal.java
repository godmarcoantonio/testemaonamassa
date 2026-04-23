import java.math.BigDecimal;    //classe BigDecimal dentro do pacote java.math como pedido para salario
import java.math.RoundingMode;
import java.time.LocalDate;     //classe LocalDate dentro do pacote java.time para dataNascimento
import java.time.Period;
import java.util.*;

//3 Deve conter uma classe Principal para executar as seguintes ações ou requisitos:
public class Principal {
    public static void main(String[] args) {
        //algumas váriaveis para serem utilizadas em requisitos posteriores
        String nomedomaisvelho = "";
        int idadedomaisvelho = 0;

        BigDecimal totalSalarios = new BigDecimal("0.00");

        BigDecimal salariominimo = new BigDecimal("1212.00");
        
        List<Funcionario> funcionariosoperador = new ArrayList<>();
        List<Funcionario> funcionarioscoordenador = new ArrayList<>();
        List<Funcionario> funcionariosdiretor = new ArrayList<>();
        List<Funcionario> funcionariosrecepcionista = new ArrayList<>();
        List<Funcionario> funcionarioscontador = new ArrayList<>();
        List<Funcionario> funcionariosgerente = new ArrayList<>();
        List<Funcionario> funcionarioseletricista = new ArrayList<>();
       
        //3.1 Inserir todos os funcionários, na mesma ordem e informações da tabela acima.
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.58"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));


        //3.2 – Remover o funcionário “João”                
        for (Funcionario f : funcionarios) {
            if(f.getNome().equalsIgnoreCase("joão")){
                funcionarios.remove(f);
                break;
            }
        }
        

        //3.3 – Imprimir todos (formatação no toString da classe Funcionario)
        //eu fiz uma formatacao do dinheiro com . pra milhar e , para decimal com
        //classes especificas pra isso, mas depois como ja estava saindo no formato brasileiro sem mexer deixei        
        for(Funcionario f: funcionarios){
            System.out.println(f.toString());
        }

        //3.4 – Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.        
        for(Funcionario f: funcionarios){
            f.setSalario(f.getSalario().multiply(new BigDecimal("1.10")));           
        }

        //3.5 – Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.        
        Map<String, List<Funcionario>> agrupadosPorFuncao = new HashMap<>();
        for(Funcionario f: funcionarios){
            if(f.getFuncao().equalsIgnoreCase("operador")){
                funcionariosoperador.add(f);
                agrupadosPorFuncao.put("Operador", funcionariosoperador);
                continue;
            }
            if(f.getFuncao().equalsIgnoreCase("coordenador")){
                funcionarioscoordenador.add(f);
                agrupadosPorFuncao.put("Coordenador", funcionarioscoordenador);
                continue;
            }
            if(f.getFuncao().equalsIgnoreCase("diretor")){
                funcionariosdiretor.add(f);
                agrupadosPorFuncao.put("Diretor", funcionariosdiretor);
                continue;
            }
            if(f.getFuncao().equalsIgnoreCase("recepcionista")){
                funcionariosrecepcionista.add(f);
                agrupadosPorFuncao.put("Recepcionista", funcionariosrecepcionista);
                continue;
            }
            if(f.getFuncao().equalsIgnoreCase("contador")){
                funcionarioscontador.add(f);
                agrupadosPorFuncao.put("Contador", funcionarioscontador);
                continue;
            }
            if(f.getFuncao().equalsIgnoreCase("gerente")){
                funcionariosgerente.add(f);
                agrupadosPorFuncao.put("Gerente", funcionariosgerente);
                continue;
            }
            if(f.getFuncao().equalsIgnoreCase("eletricista")){
                funcionarioseletricista.add(f);
                agrupadosPorFuncao.put("Eletricista", funcionarioseletricista);
                continue;
            }
        }

        //3.6 Imprimir os funcionários, agrupados por função.        
        System.out.println("\n--- Agrupados por Função ---");
        for(String chave: agrupadosPorFuncao.keySet()){
            System.out.println("Função: " + chave);
            System.out.println(agrupadosPorFuncao.get(chave).toString());
        }

        //3.8 Imprimir os funcionários que fazem aniversário no mês 10 e 12.       
        System.out.println("\n--- Aniversariantes Outubro e Dezembro ---");
        for(Funcionario f: funcionarios){
            if(f.getDataNascimento().getMonthValue() == 10 || f.getDataNascimento().getMonthValue() == 12){
                System.out.println(f.getNome() + " - " + f.getDataNascimento().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            }
        
        }

        // 3.9 Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.        
        for(Funcionario f: funcionarios){
            if(idadedomaisvelho <= Period.between(f.getDataNascimento(), LocalDate.now()).getYears()){
                idadedomaisvelho = Period.between(f.getDataNascimento(), LocalDate.now()).getYears();
                nomedomaisvelho = f.getNome();
            }
            
        }
        System.out.println("\n--- Funcionário com Maior Idade ---");
        System.out.println("Nome: " + nomedomaisvelho + " | Idade: " + idadedomaisvelho);

        // 3.10 Imprimir a lista de funcionários por ordem alfabética.        
        System.out.println("\n--- Ordem Alfabética ---");
        funcionarios.sort(Comparator.comparing(Pessoa::getNome));
        for(Funcionario f: funcionarios){
            System.out.println(f.getNome());
        }

        //3.11 Imprimir o total dos salários dos funcionários.        
        for(Funcionario f: funcionarios ){
            totalSalarios = totalSalarios.add(f.getSalario());
        }
        System.out.printf("\nTotal dos Salários: R$ %,.2f%n", totalSalarios);


        //3.12 Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.        
        System.out.println("\n--- Salários Mínimos por Funcionário ---");
        for(Funcionario f: funcionarios){
            BigDecimal qtdSalarios = f.getSalario().divide(salariominimo, 2, RoundingMode.HALF_UP);
            System.out.println(f.getNome() + " ganha " + qtdSalarios + " salários mínimos.");
        }

    }
}