package br.edu.tde01;

import java.util.Comparator;
import java.util.Map;

/**
 * Demonstração do TreeMap
 *
 * TreeMap armazena pares chave-valor em uma árvore balanceada (Red-Black Tree).
 * As chaves são mantidas em ordem natural crescente automaticamente (ou por
 * Comparator). Ideal para dados que precisam ser exibidos ordenados por chave.
 */
public class TreeMap {

    public static void executar() {
        System.out.println("========================================");
        System.out.println("          DEMO: TreeMap                 ");
        System.out.println("========================================");

        // --- INSERÇÃO ---
        System.out.println("\n[ INSERÇÃO ]");
        java.util.TreeMap<String, Double> notasAlunos = new java.util.TreeMap<>();

        notasAlunos.put("Carlos", 7.5);
        notasAlunos.put("Ana", 9.2);
        notasAlunos.put("Beatriz", 8.0);
        notasAlunos.put("Daniel", 6.4);
        notasAlunos.put("Fernanda", 9.8);

        System.out.println("Notas dos alunos (inseridas fora de ordem):");
        System.out.println("  " + notasAlunos + " <- ordenado por nome automaticamente!");

        // --- COMPORTAMENTO ESPECÍFICO: chaves ordenadas automaticamente ---
        System.out.println("\n[ COMPORTAMENTO ESPECÍFICO - CHAVES ORDENADAS ]");
        java.util.TreeMap<Integer, String> ranking = new java.util.TreeMap<>();
        ranking.put(3, "Bronze");
        ranking.put(1, "Ouro");
        ranking.put(5, "Participação");
        ranking.put(2, "Prata");
        ranking.put(4, "Menção Honrosa");

        System.out.println("Ranking inserido fora de ordem:");
        System.out.println("  " + ranking + " <- ordenado por posição automaticamente!");

        // --- BUSCA ---
        System.out.println("\n[ BUSCA ]");
        System.out.println("Nota de 'Ana': " + notasAlunos.get("Ana"));
        System.out.println("Nota de 'Pedro' (não existe): " + notasAlunos.get("Pedro"));
        System.out.println("Contém chave 'Carlos'? " + notasAlunos.containsKey("Carlos"));
        System.out.println("Contém valor 9.8? " + notasAlunos.containsValue(9.8));

        // Métodos específicos do TreeMap
        System.out.println("\nMétodos específicos do TreeMap:");
        System.out.println("Primeiro aluno (firstKey): " + notasAlunos.firstKey());
        System.out.println("Último aluno (lastKey): " + notasAlunos.lastKey());
        System.out.println("Chave anterior a 'Carlos' (lowerKey): " + notasAlunos.lowerKey("Carlos"));
        System.out.println("Próxima chave após 'Carlos' (higherKey): " + notasAlunos.higherKey("Carlos"));

        // SubMap: intervalo de chaves
        System.out.println("Alunos de 'B' a 'D' (subMap): " + notasAlunos.subMap("B", "D"));
        System.out.println("Alunos a partir de 'C' (tailMap): " + notasAlunos.tailMap("C"));
        System.out.println("Alunos até 'C' (headMap): " + notasAlunos.headMap("C"));

        // --- REMOÇÃO ---
        System.out.println("\n[ REMOÇÃO ]");
        notasAlunos.remove("Daniel");
        System.out.println("Após remover 'Daniel': " + notasAlunos);

        Map.Entry<String, Double> primeiroRemovido = notasAlunos.pollFirstEntry();
        System.out.println("Removido primeiro entry (pollFirstEntry): " + primeiroRemovido);
        System.out.println("Mapa restante: " + notasAlunos);

        // --- ITERAÇÃO ---
        System.out.println("\n[ ITERAÇÃO ]");
        System.out.println("Percorrendo em ordem alfabética por nome:");
        for (Map.Entry<String, Double> entrada : notasAlunos.entrySet()) {
            System.out.printf("  %-10s -> %.1f%n", entrada.getKey(), entrada.getValue());
        }

        System.out.println("\nPercorrendo em ordem inversa (descendingMap):");
        for (Map.Entry<String, Double> entrada : notasAlunos.descendingMap().entrySet()) {
            System.out.printf("  %-10s -> %.1f%n", entrada.getKey(), entrada.getValue());
        }

        // --- ORDENAÇÃO PERSONALIZADA COM COMPARATOR ---
        System.out.println("\n[ ORDENAÇÃO PERSONALIZADA COM COMPARATOR ]");
        // Ordenar em ordem decrescente de chave
        java.util.TreeMap<Integer, String> ordemDecrescente = new java.util.TreeMap<>(Comparator.reverseOrder());
        ordemDecrescente.put(10, "Janeiro");
        ordemDecrescente.put(3, "Março");
        ordemDecrescente.put(7, "Julho");
        ordemDecrescente.put(1, "Janeiro");
        ordemDecrescente.put(12, "Dezembro");

        System.out.println("Meses em ordem decrescente de número: " + ordemDecrescente);
    }
}
