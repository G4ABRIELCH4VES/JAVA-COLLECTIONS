package br.edu.tde01;

import java.util.Iterator;
import java.util.Set;

/**
 * Demonstração do HashSet
 *
 * HashSet armazena elementos usando tabela hash. Não permite duplicatas,
 * não garante ordem de inserção, e oferece operações de busca, inserção
 * e remoção em tempo O(1) na maioria dos casos.
 */
public class HashSet {

    public static void executar() {
        System.out.println("========================================");
        System.out.println("          DEMO: HashSet                 ");
        System.out.println("========================================");

        // --- INSERÇÃO ---
        System.out.println("\n[ INSERÇÃO ]");
        Set<String> emails = new java.util.HashSet<>();

        emails.add("ana@email.com");
        emails.add("carlos@email.com");
        emails.add("beatriz@email.com");
        emails.add("daniel@email.com");

        System.out.println("E-mails cadastrados: " + emails);
        System.out.println("Quantidade: " + emails.size());

        // --- COMPORTAMENTO ESPECÍFICO: sem duplicatas ---
        System.out.println("\n[ COMPORTAMENTO ESPECÍFICO - SEM DUPLICATAS ]");
        boolean adicionado = emails.add("ana@email.com"); // tentativa de duplicata
        System.out.println("Tentando adicionar 'ana@email.com' novamente...");
        System.out.println("Foi adicionado? " + adicionado);
        System.out.println("E-mails após tentativa: " + emails);
        System.out.println("Tamanho continua: " + emails.size());

        // --- BUSCA ---
        System.out.println("\n[ BUSCA ]");
        System.out.println("Contém 'carlos@email.com'? " + emails.contains("carlos@email.com"));
        System.out.println("Contém 'fake@email.com'? " + emails.contains("fake@email.com"));

        // --- REMOÇÃO ---
        System.out.println("\n[ REMOÇÃO ]");
        boolean removido = emails.remove("daniel@email.com");
        System.out.println("'daniel@email.com' removido? " + removido);
        System.out.println("E-mails após remoção: " + emails);

        // Tentar remover elemento inexistente
        boolean naoExiste = emails.remove("xyz@email.com");
        System.out.println("Tentou remover 'xyz@email.com': " + naoExiste);

        // --- ITERAÇÃO ---
        System.out.println("\n[ ITERAÇÃO ]");
        System.out.println("Percorrendo com for-each (a ordem pode variar):");
        for (String email : emails) {
            System.out.println("  -> " + email);
        }

        System.out.println("\nPercorrendo com Iterator:");
        Iterator<String> iterator = emails.iterator();
        while (iterator.hasNext()) {
            System.out.println("  -> " + iterator.next());
        }

        // --- OPERAÇÕES DE CONJUNTO ---
        System.out.println("\n[ OPERAÇÕES DE CONJUNTO ]");
        Set<String> turmaA = new java.util.HashSet<>(Set.of("Ana", "Carlos", "Bruno"));
        Set<String> turmaB = new java.util.HashSet<>(Set.of("Carlos", "Bruno", "Diana"));

        // União
        Set<String> uniao = new java.util.HashSet<>(turmaA);
        uniao.addAll(turmaB);
        System.out.println("Turma A: " + turmaA);
        System.out.println("Turma B: " + turmaB);
        System.out.println("União (sem duplicatas): " + uniao);

        // Interseção
        Set<String> intersecao = new java.util.HashSet<>(turmaA);
        intersecao.retainAll(turmaB);
        System.out.println("Interseção (em comum): " + intersecao);
    }
}
