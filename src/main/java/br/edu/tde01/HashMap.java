package br.edu.tde01;

import java.util.Map;

/**
 * Demonstração do HashMap
 *
 * HashMap armazena pares chave-valor usando tabela hash. As chaves são únicas,
 * os valores podem se repetir. Oferece busca, inserção e remoção em O(1).
 * Não garante ordem das chaves.
 */
public class HashMap {

    public static void executar() {
        System.out.println("========================================");
        System.out.println("          DEMO: HashMap                 ");
        System.out.println("========================================");

        // --- INSERÇÃO ---
        System.out.println("\n[ INSERÇÃO ]");
        Map<Integer, String> alunos = new java.util.HashMap<>();

        alunos.put(2024001, "Ana Carolina Silva");
        alunos.put(2024002, "Bruno Ferreira");
        alunos.put(2024003, "Carla Mendes");
        alunos.put(2024004, "Daniel Souza");
        alunos.put(2024005, "Elena Rodrigues");

        System.out.println("Cadastro de alunos: " + alunos);

        // Atualização de valor com a mesma chave
        System.out.println("\nAtualizando aluno 2024002 de 'Bruno Ferreira' para 'Bruno Ferreira Santos'...");
        alunos.put(2024002, "Bruno Ferreira Santos");
        System.out.println("Cadastro atualizado: " + alunos);

        // putIfAbsent: só insere se a chave não existir
        alunos.putIfAbsent(2024003, "Carla M. Souza"); // não altera, 2024003 já existe
        alunos.putIfAbsent(2024006, "Felipe Santos");  // insere, 2024006 é novo
        System.out.println("Após putIfAbsent: " + alunos);

        // --- BUSCA ---
        System.out.println("\n[ BUSCA ]");
        System.out.println("Aluno com matrícula 2024003: " + alunos.get(2024003));
        System.out.println("Aluno com matrícula 9999999: " + alunos.get(9999999)); // retorna null

        // getOrDefault: retorna valor padrão se chave não existir
        String resultado = alunos.getOrDefault(9999999, "Aluno não encontrado");
        System.out.println("Matrícula 9999999 (getOrDefault): " + resultado);

        System.out.println("Contém matrícula 2024004? " + alunos.containsKey(2024004));
        System.out.println("Contém aluno 'Ana Carolina Silva'? " + alunos.containsValue("Ana Carolina Silva"));

        // --- REMOÇÃO ---
        System.out.println("\n[ REMOÇÃO ]");
        String removido = alunos.remove(2024005);
        System.out.println("Aluno removido (matrícula 2024005): " + removido);
        System.out.println("Cadastro após remoção: " + alunos);

        // --- ITERAÇÃO ---
        System.out.println("\n[ ITERAÇÃO ]");
        System.out.println("Iterando sobre matrículas (keySet):");
        for (Integer matricula : alunos.keySet()) {
            System.out.println("  Matrícula: " + matricula);
        }

        System.out.println("\nIterando sobre nomes (values):");
        for (String nome : alunos.values()) {
            System.out.println("  Aluno: " + nome);
        }

        System.out.println("\nIterando sobre pares matrícula-nome (entrySet):");
        for (Map.Entry<Integer, String> entrada : alunos.entrySet()) {
            System.out.println("  [" + entrada.getKey() + "] => " + entrada.getValue());
        }

        // --- COMPORTAMENTO ESPECÍFICO ---
        System.out.println("\n[ COMPORTAMENTO ESPECÍFICO ]");

        // Contagem de frequência de palavras
        System.out.println("Contando frequência de palavras:");
        String[] palavras = {"java", "python", "java", "c", "python", "java", "go"};
        Map<String, Integer> frequencia = new java.util.HashMap<>();

        for (String palavra : palavras) {
            frequencia.put(palavra, frequencia.getOrDefault(palavra, 0) + 1);
        }
        System.out.println("  " + frequencia);

        // forEach com lambda
        System.out.println("\nUsando forEach com lambda:");
        alunos.forEach((matricula, nome) ->
                System.out.println("  Matrícula " + matricula + " -> " + nome)
        );
    }
}
