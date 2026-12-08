package petshop;

/**
 * CLASSE DE MODELO
 * Representa um animal. É só um "pacote de dados": atributos privados
 * (encapsulamento) + getters para ler e setters para alterar.
 */
public class Animal {

    // Atributos privados: só podem ser acessados pelos métodos da própria classe.
    private int codigo;
    private String nome;
    private String especie;
    private String raca;
    private int idade;
    private String responsavel;

    // Construtor: chamado quando fazemos "new Animal(...)" e já preenche tudo.
    public Animal(int codigo, String nome, String especie, String raca, int idade, String responsavel) {
        this.codigo = codigo;           // "this" = este objeto (diferencia atributo de parâmetro)
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
        this.responsavel = responsavel;
    }

    // Getters: devolvem o valor do atributo.
    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getEspecie() { return especie; }
    public String getRaca() { return raca; }
    public int getIdade() { return idade; }
    public String getResponsavel() { return responsavel; }

    // Setters: alteram o valor do atributo (o código não muda, por isso não tem setter).
    public void setNome(String nome) { this.nome = nome; }
    public void setEspecie(String especie) { this.especie = especie; }
    public void setRaca(String raca) { this.raca = raca; }
    public void setIdade(int idade) { this.idade = idade; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
}
