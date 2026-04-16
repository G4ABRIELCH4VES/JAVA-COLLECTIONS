package br.edu.tde01.cenario;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * ============================================================
 *  PARTE 3 – Validação do Aprendizado
 *  Cenário Prático: Sistema de Cadastro de Alunos
 * ============================================================
 *
 * DESCRIÇÃO DO CENÁRIO:
 * Uma instituição de ensino precisa de um sistema para:
 *   1. Manter um cadastro de alunos para consulta rápida por matrícula
 *   2. Controlar o histórico de matrículas (ordem cronológica)
 *   3. Processar atendimentos na secretaria na ordem de chegada
 *   4. Garantir que não haja emails duplicados cadastrados
 *   5. Exibir relatórios de alunos e cursos em ordem alfabética
 *   6. Gerar relatório de notas com alunos ordenados por nome
 *
 * ESTRUTURAS ESCOLHIDAS E JUSTIFICATIVAS:
 * ┌─────────────────┬─────────────────────────────────────────────────────┐
 * │ Estrutura        │ Papel no sistema                                    │
 * ├─────────────────┼─────────────────────────────────────────────────────┤
 * │ HashMap          │ Cadastro principal: busca instantânea por matrícula │
 * │ ArrayList        │ Histórico de matrículas: importa a ordem cronológica│
 * │ LinkedList       │ Fila de atendimento na secretaria (FIFO)            │
 * │ HashSet          │ Emails cadastrados: sem duplicatas, busca O(1)      │
 * │ TreeSet          │ Cursos únicos em ordem alfabética automática        │
 * │ TreeMap          │ Relatório de notas com alunos ordenados por nome    │
 * └─────────────────┴─────────────────────────────────────────────────────┘
 */
public class SistemaCadastroAlunos {

    // ── CADASTRO: HashMap<matricula, Aluno> ────────────────────────────────────
    //
    // POR QUE HashMap?
    //   O requisito mais frequente do sistema é "buscar aluno pela matrícula".
    //   HashMap faz isso em O(1) usando a chave como índice direto (hash).
    //   Alternativa errada seria ArrayList: percorrer todos os alunos O(n)
    //   cada vez que a secretaria consulta uma matrícula seria inaceitável.
    //
    // QUANDO NÃO USAR HashMap aqui?
    //   Se o relatório de alunos precisasse sempre aparecer ordenado por
    //   matrícula, usaríamos TreeMap. Mas como a ordenação só é necessária
    //   em relatórios pontuais, a performance do HashMap diário vale mais.
    //
    private final Map<String, Aluno> cadastro = new HashMap<>();


    // ── HISTÓRICO DE MATRÍCULAS: ArrayList<Aluno> ──────────────────────────────
    //
    // POR QUE ArrayList?
    //   O histórico de matrículas precisa manter a ordem cronológica exata
    //   (qual aluno se matriculou primeiro, segundo, etc.) e permitir consultas
    //   como "qual foi o 5º aluno matriculado hoje?" (acesso por índice).
    //   ArrayList é ideal: mantém ordem de inserção e acesso por índice O(1).
    //
    // POR QUE NÃO LinkedList aqui?
    //   O histórico é quase só leitura após a inserção. ArrayList tem
    //   melhor desempenho de leitura e menor consumo de memória.
    //
    private final List<Aluno> historicoMatriculas = new ArrayList<>();


    // ── FILA DE ATENDIMENTO: LinkedList<String> ────────────────────────────────
    //
    // POR QUE LinkedList (como Queue)?
    //   Atendimentos na secretaria devem ser processados na ordem de chegada: FIFO.
    //   LinkedList implementa a interface Queue e é eficiente para inserção
    //   no fim (offer) e remoção no início (poll) em O(1).
    //
    // POR QUE NÃO ArrayList aqui?
    //   ArrayList remove o primeiro elemento em O(n) pois precisa deslocar
    //   todos os outros. Em uma fila de atendimento com muitas pessoas, isso
    //   causaria degradação de performance.
    //
    private final Queue<String> filaAtendimento = new LinkedList<>();


    // ── EMAILS: HashSet<String> ────────────────────────────────────────────────
    //
    // POR QUE HashSet?
    //   Emails são únicos — não pode haver duplicatas no cadastro.
    //   HashSet garante isso automaticamente e verifica existência em O(1).
    //   Não há necessidade de ordem: apenas precisamos saber "este email
    //   já está cadastrado?".
    //
    // POR QUE NÃO TreeSet aqui?
    //   Se precisássemos exibir a lista de emails em ordem
    //   alfabética com frequência, TreeSet valeria a pena. Mas como
    //   a operação dominante é "verificar se já existe", HashSet é superior.
    //
    private final Set<String> emails = new HashSet<>();


    // ── CURSOS: TreeSet<String> ────────────────────────────────────────────────
    //
    // POR QUE TreeSet?
    //   Os cursos devem sempre aparecer em ordem alfabética nos
    //   menus e relatórios, sem duplicatas. TreeSet resolve os dois
    //   requisitos automaticamente, sem precisar chamar sort() manualmente.
    //
    // POR QUE NÃO HashSet aqui?
    //   HashSet não garante ordem. Cada vez que exibíssemos os cursos
    //   precisaríamos ordená-los na hora — código extra e desnecessário.
    //
    private final Set<String> cursos = new TreeSet<>();


    // ── RELATÓRIO DE NOTAS: TreeMap<nome, nota> ────────────────────────────────
    //
    // POR QUE TreeMap?
    //   O relatório de notas é consultado por coordenadores e deve listar
    //   os alunos em ordem alfabética por nome para fácil localização.
    //   TreeMap mantém as chaves (nomes) ordenadas automaticamente.
    //
    // POR QUE NÃO HashMap aqui?
    //   HashMap não garante ordem. Gerar o relatório exigiria coletar
    //   as entradas e ordenar em toda chamada — menos eficiente.
    //
    private final TreeMap<String, Double> relatorioNotas = new TreeMap<>();


    // ════════════════════════════════════════════════════════════════════════
    //  OPERAÇÕES DO SISTEMA
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Cadastra um aluno no sistema.
     * Atualiza o cadastro (HashMap), histórico (ArrayList),
     * cursos (TreeSet) e relatório de notas (TreeMap).
     */
    public void cadastrarAluno(Aluno aluno) {
        // HashMap: O(1) — inserção por matrícula para busca futura
        cadastro.put(aluno.getMatricula(), aluno);

        // ArrayList: mantém registro cronológico da matrícula
        historicoMatriculas.add(aluno);

        // TreeSet: adiciona o curso automaticamente em ordem, sem duplicata
        cursos.add(aluno.getCurso());

        // TreeMap: atualiza o relatório de notas (nota por aluno)
        relatorioNotas.put(aluno.getNome(), aluno.getNota());

        System.out.println("Aluno cadastrado: " + aluno);
    }

    /**
     * Busca aluno pela matrícula usando o HashMap.
     * Operação O(1) — não importa quantos alunos existam no sistema.
     */
    public Aluno buscarPorMatricula(String matricula) {
        // HashMap.get() é O(1): ideal para consultas rápidas na secretaria
        return cadastro.get(matricula);
    }

    /**
     * Remove aluno do sistema.
     * Limpa em todas as estruturas relevantes.
     */
    public void removerAluno(String matricula) {
        Aluno aluno = cadastro.remove(matricula); // HashMap: O(1)
        if (aluno != null) {
            historicoMatriculas.remove(aluno);          // ArrayList: O(n)
            relatorioNotas.remove(aluno.getNome());     // TreeMap: O(log n)
            System.out.println("Aluno removido: " + aluno.getNome());
        }
    }

    /**
     * Adiciona email ao cadastro.
     * HashSet rejeita automaticamente emails duplicados.
     */
    public void cadastrarEmail(String email) {
        // HashSet.add() retorna false se já existir — comportamento automático
        boolean adicionado = emails.add(email);
        if (adicionado) {
            System.out.println("Email cadastrado: " + email);
        } else {
            System.out.println("AVISO: Email " + email + " já está cadastrado!");
        }
    }

    /**
     * Registra um aluno na fila de atendimento da secretaria.
     * LinkedList (Queue) garante atendimento FIFO.
     */
    public void registrarAtendimento(String descricaoAtendimento) {
        filaAtendimento.offer(descricaoAtendimento); // insere no fim da fila: O(1)
        System.out.println("Atendimento registrado na fila: " + descricaoAtendimento);
    }

    /**
     * Processa o próximo atendimento da fila (o mais antigo — FIFO).
     */
    public void processarProximoAtendimento() {
        // LinkedList.poll() remove e retorna o primeiro da fila: O(1)
        String atendimento = filaAtendimento.poll();
        if (atendimento != null) {
            System.out.println("Processando atendimento: " + atendimento);
        } else {
            System.out.println("Nenhum atendimento pendente na fila.");
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    //  RELATÓRIOS
    // ════════════════════════════════════════════════════════════════════════

    public void exibirCadastro() {
        System.out.println("\n--- Cadastro de Alunos (HashMap - sem ordem garantida) ---");
        // HashMap itera sem ordem definida — aceitável pois o cadastro
        // é usado principalmente para buscas pontuais, não para exibição
        cadastro.forEach((matricula, aluno) ->
                System.out.printf("  %-10s => %s%n", matricula, aluno.getNome()));
    }

    public void exibirHistoricoMatriculas() {
        System.out.println("\n--- Histórico de Matrículas (ArrayList - ordem cronológica) ---");
        // ArrayList mantém exatamente a ordem em que os alunos se matricularam
        for (int i = 0; i < historicoMatriculas.size(); i++) {
            System.out.printf("  %dª matrícula: %s%n", i + 1, historicoMatriculas.get(i).getNome());
        }
    }

    public void exibirCursos() {
        System.out.println("\n--- Cursos Disponíveis (TreeSet - ordem alfabética automática) ---");
        // TreeSet já entrega os cursos em ordem — zero esforço extra
        for (String curso : cursos) {
            System.out.println("  -> " + curso);
        }
    }

    public void exibirRelatorioNotas() {
        System.out.println("\n--- Relatório de Notas (TreeMap - ordenado por nome do aluno) ---");
        // TreeMap exibe automaticamente em ordem alfabética por nome
        double somaNotas = 0;
        int count = 0;
        for (Map.Entry<String, Double> entry : relatorioNotas.entrySet()) {
            System.out.printf("  %-25s Nota: %5.2f%n", entry.getKey(), entry.getValue());
            somaNotas += entry.getValue();
            count++;
        }
        if (count > 0) {
            System.out.printf("  %-25s Média: %5.2f%n", "MÉDIA GERAL:", somaNotas / count);
        }
    }

    public void exibirFilaAtendimento() {
        System.out.println("\n--- Fila de Atendimento (LinkedList/Queue - ordem FIFO) ---");
        if (filaAtendimento.isEmpty()) {
            System.out.println("  Nenhum atendimento pendente.");
        } else {
            // peek() mostra o próximo sem remover
            System.out.println("  Próximo a ser atendido: " + filaAtendimento.peek());
            System.out.println("  Total na fila: " + filaAtendimento.size());
            filaAtendimento.forEach(a -> System.out.println("  -> " + a));
        }
    }

    public void exibirEmails() {
        System.out.println("\n--- Emails Cadastrados (HashSet - únicos, sem ordem) ---");
        for (String email : emails) {
            System.out.println("  Email: " + email);
        }
    }


    // ════════════════════════════════════════════════════════════════════════
    //  MÉTODO PRINCIPAL DO CENÁRIO
    // ════════════════════════════════════════════════════════════════════════

    public static void executar() {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║  PARTE 3 – Cenário Prático                           ║");
        System.out.println("║  Sistema de Cadastro de Alunos - Instituição de Ensino║");
        System.out.println("╚══════════════════════════════════════════════════════╝");

        SistemaCadastroAlunos sistema = new SistemaCadastroAlunos();

        // ── 1. CADASTRO DE EMAILS (HashSet) ───────────────────────────────────
        System.out.println("\n═══ CADASTRANDO EMAILS (HashSet) ═══");
        System.out.println("Justificativa: Email é único por natureza. HashSet garante");
        System.out.println("isso automaticamente e verifica existência em O(1).\n");

        sistema.cadastrarEmail("joao.silva@email.com");
        sistema.cadastrarEmail("maria.santos@email.com");
        sistema.cadastrarEmail("pedro.oliveira@email.com");
        sistema.cadastrarEmail("joao.silva@email.com"); // duplicata — deve ser bloqueada

        // ── 2. CADASTRO DE ALUNOS (HashMap + ArrayList + TreeSet + TreeMap) ───
        System.out.println("\n═══ CADASTRANDO ALUNOS ═══");
        System.out.println("Justificativa: cada estrutura cumpre seu papel específico.");
        System.out.println("HashMap para busca rápida, ArrayList para histórico ordenado,");
        System.out.println("TreeSet para cursos únicos em ordem, TreeMap para relatório.\n");

        sistema.cadastrarAluno(new Aluno("2024001", "Ana Carolina Silva",    "Engenharia de Software", 8.5, 20));
        sistema.cadastrarAluno(new Aluno("2024002", "Bruno Ferreira",        "Ciência da Computação",  7.8, 22));
        sistema.cadastrarAluno(new Aluno("2024003", "Carla Mendes",          "Sistemas de Informação", 9.2, 19));
        sistema.cadastrarAluno(new Aluno("2024004", "Daniel Souza",          "Engenharia de Software", 6.5, 21));
        sistema.cadastrarAluno(new Aluno("2024005", "Elena Rodrigues",       "Análise de Dados",       8.9, 23));
        sistema.cadastrarAluno(new Aluno("2024006", "Felipe Santos",         "Ciência da Computação",  7.2, 20));
        sistema.cadastrarAluno(new Aluno("2024007", "Gabriela Lima",         "Análise de Dados",       9.5, 22));

        // ── 3. BUSCA POR MATRÍCULA (HashMap) ──────────────────────────────────
        System.out.println("\n═══ BUSCANDO ALUNO POR MATRÍCULA (HashMap) ═══");
        System.out.println("Justificativa: HashMap.get() é O(1) — a secretaria consulta");
        System.out.println("a matrícula e o aluno é retornado instantaneamente.\n");

        Aluno encontrado = sistema.buscarPorMatricula("2024003");
        System.out.println("Busca por 2024003: " + encontrado);

        Aluno naoExiste = sistema.buscarPorMatricula("2024999");
        System.out.println("Busca por 2024999: " + (naoExiste == null ? "Aluno não encontrado" : naoExiste));

        // ── 4. FILA DE ATENDIMENTO NA SECRETARIA (LinkedList/Queue) ───────────
        System.out.println("\n═══ REGISTRANDO ATENDIMENTOS (LinkedList/Queue) ═══");
        System.out.println("Justificativa: alunos chegam na secretaria e devem ser");
        System.out.println("atendidos na ordem de chegada (FIFO). LinkedList como Queue");
        System.out.println("faz inserção e remoção nas extremidades em O(1).\n");

        sistema.registrarAtendimento("Ana Carolina - Solicitar histórico escolar");
        sistema.registrarAtendimento("Bruno Ferreira - Trancamento de matrícula");
        sistema.registrarAtendimento("Carla Mendes - Declaração de matrícula");

        sistema.exibirFilaAtendimento();

        System.out.println("\nProcessando atendimentos em ordem FIFO:");
        sistema.processarProximoAtendimento();
        sistema.processarProximoAtendimento();
        sistema.exibirFilaAtendimento();

        // ── 5. REMOÇÃO DE ALUNO ────────────────────────────────────────────────
        System.out.println("\n═══ REMOVENDO ALUNO (Trancamento) ═══");
        sistema.removerAluno("2024006");

        // ── 6. RELATÓRIOS ─────────────────────────────────────────────────────
        System.out.println("\n═══ RELATÓRIOS DO SISTEMA ═══");

        sistema.exibirHistoricoMatriculas(); // ArrayList: ordem cronológica

        sistema.exibirCursos();              // TreeSet: ordem alfabética automática

        sistema.exibirRelatorioNotas();      // TreeMap: alunos em ordem alfabética

        sistema.exibirCadastro();            // HashMap: ordem não garantida (OK para cadastro)

        sistema.exibirEmails();              // HashSet: sem ordem (só unicidade importa)

        // ── 7. RESUMO DAS JUSTIFICATIVAS ──────────────────────────────────────
        System.out.println("\n═══ RESUMO: POR QUE CADA ESTRUTURA FOI ESCOLHIDA ═══\n");
        System.out.println("  HashMap  (cadastro)     : busca por matrícula em O(1). A operação");
        System.out.println("                            mais frequente do sistema exige velocidade máxima.");
        System.out.println();
        System.out.println("  ArrayList (histórico)   : registra a ordem exata de matrícula dos");
        System.out.println("                            alunos. Acesso por posição (ex: '3ª matrícula').");
        System.out.println();
        System.out.println("  LinkedList (fila)       : atendimentos processados em FIFO. Inserção e");
        System.out.println("                            remoção nas extremidades em O(1), sem deslocar elementos.");
        System.out.println();
        System.out.println("  HashSet  (emails)       : impede email duplicado automaticamente.");
        System.out.println("                            Verificação de existência em O(1).");
        System.out.println();
        System.out.println("  TreeSet  (cursos)       : cursos únicos e sempre em ordem");
        System.out.println("                            alfabética sem precisar chamar sort().");
        System.out.println();
        System.out.println("  TreeMap  (relatório)    : relatório de notas com alunos");
        System.out.println("                            ordenados automaticamente por nome.");
    }
}
