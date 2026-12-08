package petshop;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * CLASSE QUE GUARDA OS DADOS E AS REGRAS
 * Mantém a lista de animais na memória e grava tudo em um arquivo de texto
 * (dados/animais.txt) a cada mudança. Uma linha do arquivo = um animal,
 * com os campos separados por ponto e vírgula:
 *
 *      codigo;nome;especie;raca;idade;responsavel
 *
 * As telas NÃO mexem no arquivo: elas só chamam os métodos desta classe.
 */
public class GerenciadorAnimais {

    // A lista com todos os animais cadastrados.
    private final List<Animal> animais = new ArrayList<>();

    // Caminho do arquivo (pasta "dados" dentro da pasta do projeto).
    private final Path arquivo = Paths.get("dados", "animais.txt");

    // Construtor: ao criar o gerenciador, já carrega o que estava salvo.
    public GerenciadorAnimais() {
        carregar();
    }

    // ------------------------------------------------------------ operações

    /** Devolve uma cópia da lista (assim ninguém altera a lista original sem querer). */
    public List<Animal> listar() {
        return new ArrayList<>(animais);
    }

    /** Cadastra um animal novo. Lança erro se os dados forem inválidos ou o código já existir. */
    public void adicionar(Animal novo) {
        validar(novo);
        if (buscarPorCodigo(novo.getCodigo()) != null) {
            throw new IllegalArgumentException("Já existe um animal com este código.");
        }
        animais.add(novo);
        salvar();
    }

    /** Troca os dados de um animal já existente (procura pelo código). */
    public void atualizar(Animal alterado) {
        validar(alterado);
        Animal antigo = buscarPorCodigo(alterado.getCodigo());
        if (antigo == null) {
            throw new IllegalArgumentException("Animal não encontrado.");
        }
        animais.set(animais.indexOf(antigo), alterado); // substitui na mesma posição
        salvar();
    }

    /** Remove o animal que tem o código informado. */
    public void remover(int codigo) {
        Animal animal = buscarPorCodigo(codigo);
        if (animal == null) {
            throw new IllegalArgumentException("Animal não encontrado.");
        }
        animais.remove(animal);
        salvar();
    }

    /**
     * Pesquisa por um campo. "campo" é o texto escolhido na tela
     * (Nome, Código, Espécie, Raça, Idade ou Responsável).
     * Se o termo estiver vazio, devolve todos.
     */
    public List<Animal> pesquisar(String campo, String termo) {
        List<Animal> resultado = new ArrayList<>();
        termo = termo.trim().toLowerCase();

        for (Animal a : animais) {                       // percorre todos os animais
            boolean combina;
            switch (campo) {
                case "Código":      combina = String.valueOf(a.getCodigo()).equals(termo); break;
                case "Idade":       combina = String.valueOf(a.getIdade()).equals(termo); break;
                case "Espécie":     combina = a.getEspecie().toLowerCase().contains(termo); break;
                case "Raça":        combina = a.getRaca().toLowerCase().contains(termo); break;
                case "Responsável": combina = a.getResponsavel().toLowerCase().contains(termo); break;
                default:            combina = a.getNome().toLowerCase().contains(termo); // "Nome"
            }
            if (termo.isEmpty() || combina) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    // ------------------------------------------------------- métodos internos

    /** Procura um animal pelo código; devolve null se não achar. */
    private Animal buscarPorCodigo(int codigo) {
        for (Animal a : animais) {
            if (a.getCodigo() == codigo) {
                return a;
            }
        }
        return null;
    }

    /** Regras de validação: se algo estiver errado, lança uma exceção com a mensagem. */
    private void validar(Animal a) {
        if (a.getCodigo() <= 0) throw new IllegalArgumentException("O código deve ser maior que zero.");
        if (a.getNome().trim().isEmpty()) throw new IllegalArgumentException("Informe o nome do animal.");
        if (a.getEspecie().trim().isEmpty()) throw new IllegalArgumentException("Informe a espécie.");
        if (a.getRaca().trim().isEmpty()) throw new IllegalArgumentException("Informe a raça.");
        if (a.getIdade() < 0) throw new IllegalArgumentException("A idade não pode ser negativa.");
        if (a.getResponsavel().trim().isEmpty()) throw new IllegalArgumentException("Informe o responsável.");
    }

    /** Grava a lista inteira no arquivo (sobrescreve o que havia). */
    private void salvar() {
        List<String> linhas = new ArrayList<>();
        for (Animal a : animais) {
            linhas.add(a.getCodigo() + ";" + limpar(a.getNome()) + ";" + limpar(a.getEspecie()) + ";"
                    + limpar(a.getRaca()) + ";" + a.getIdade() + ";" + limpar(a.getResponsavel()));
        }
        try {
            Files.createDirectories(arquivo.toAbsolutePath().getParent()); // cria a pasta "dados" se não existir
            Files.write(arquivo, linhas);                                  // grava (UTF-8)
        } catch (IOException e) {
            throw new RuntimeException("Não foi possível gravar o arquivo: " + e.getMessage());
        }
    }

    /** Lê o arquivo e preenche a lista. Se o arquivo não existir, começa vazia. */
    private void carregar() {
        if (!Files.exists(arquivo)) {
            return;
        }
        try {
            for (String linha : Files.readAllLines(arquivo)) {
                String[] p = linha.split(";", -1);  // separa os campos
                if (p.length == 6) {
                    animais.add(new Animal(Integer.parseInt(p[0]), p[1], p[2], p[3],
                            Integer.parseInt(p[4]), p[5]));
                }
            }
        } catch (IOException | NumberFormatException e) {
            throw new RuntimeException("Não foi possível ler o arquivo: " + e.getMessage());
        }
    }

    /** Troca ";" por "," para o texto não quebrar o formato do arquivo. */
    private String limpar(String texto) {
        return texto.replace(";", ",");
    }
}
