package br.edu.tde01;

import java.util.Comparator;

/**
 * Demonstração do TreeSet
 *
 * TreeSet armazena elementos em uma árvore balanceada (Red-Black Tree).
 * Não permite duplicatas e mantém os elementos em ordem natural crescente
 * (ou por Comparator personalizado) automaticamente.
 */
public class TreeSet {

    public static void executar() {
        System.out.println("========================================");
        System.out.println("          DEMO: TreeSet                 ");
        System.out.println("========================================");

        // --- INSERÇÃO ---
        System.out.println("\n[ INSERÇÃO ]");
        java.util.TreeSet<String> cidades = new java.util.TreeSet<>();

        cidades.add("São Paulo");
        cidades.add("Rio de Janeiro");
        cidades.add("Curitiba");
        cidades.add("Manaus");
        cidades.add("Brasília");
        cidades.add("Fortaleza");

        System.out.println("Cidades (inseridas em ordem aleatória): ");
        System.out.println("  " + cidades);

        // --- COMPORTAMENTO ESPECÍFICO: ordenação automática ---
        System.out.println("\n[ COMPORTAMENTO ESPECÍFICO - ORDENAÇÃO AUTOMÁTICA ]");
        java.util.TreeSet<Integer> notas = new java.util.TreeSet<>();
        notas.add(75);
        notas.add(92);
        notas.add(58);
        notas.add(88);
        notas.add(61);

        System.out.println("Notas adicionadas fora de ordem:");
        System.out.println("  " + notas + " <- ordenadas automaticamente!");

        // Sem duplicatas
        System.out.println("\n[ SEM DUPLICATAS ]");
        boolean duplicata = notas.add(88);
        System.out.println("Tentando adicionar nota 88 novamente: adicionado? " + duplicata);
        System.out.println("Notas após tentativa: " + notas);

        // --- BUSCA ---
        System.out.println("\n[ BUSCA ]");
        System.out.println("Contém São Paulo? " + cidades.contains("São Paulo"));
        System.out.println("Contém Salvador? " + cidades.contains("Salvador"));

        // Métodos específicos do TreeSet
        System.out.println("Primeira cidade (first): " + cidades.first());
        System.out.println("Última cidade (last): " + cidades.last());
        System.out.println("Maior nota abaixo de 80 (lower): " + notas.lower(80));
        System.out.println("Maior nota igual ou abaixo de 88 (floor): " + notas.floor(88));
        System.out.println("Menor nota acima de 80 (higher): " + notas.higher(80));
        System.out.println("Menor nota igual ou acima de 88 (ceiling): " + notas.ceiling(88));

        // --- REMOÇÃO ---
        System.out.println("\n[ REMOÇÃO ]");
        cidades.remove("Manaus");
        System.out.println("Após remover 'Manaus': " + cidades);

        // Remover o primeiro e o último
        String primeira = cidades.pollFirst();
        System.out.println("Removida primeira cidade (pollFirst): " + primeira);
        System.out.println("Cidades restantes: " + cidades);

        // --- ITERAÇÃO ---
        System.out.println("\n[ ITERAÇÃO ]");
        System.out.println("Percorrendo em ordem crescente (for-each):");
        for (String cidade : cidades) {
            System.out.println("  -> " + cidade);
        }

        System.out.println("\nPercorrendo em ordem decrescente (descendingSet):");
        for (String cidade : cidades.descendingSet()) {
            System.out.println("  -> " + cidade);
        }

        // --- ORDENAÇÃO PERSONALIZADA COM COMPARATOR ---
        System.out.println("\n[ ORDENAÇÃO PERSONALIZADA COM COMPARATOR ]");
        // Ordenar por tamanho do nome, depois alfabeticamente
        java.util.TreeSet<String> porTamanho = new java.util.TreeSet<>(
                Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder())
        );
        porTamanho.add("Java");
        porTamanho.add("Python");
        porTamanho.add("C");
        porTamanho.add("JavaScript");
        porTamanho.add("Go");

        System.out.println("Linguagens ordenadas por tamanho do nome: " + porTamanho);
    }
}
