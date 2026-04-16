package br.edu.tde01;

import java.util.Collections;
import java.util.List;

/**
 * Demonstração do ArrayList
 *
 * ArrayList é baseado em array dinâmico. Mantém a ordem de inserção,
 * permite duplicatas e oferece acesso rápido por índice (O(1)).
 */
public class ArrayList {

    public static void executar() {
        System.out.println("========================================");
        System.out.println("         DEMO: ArrayList                ");
        System.out.println("========================================");

        // --- INSERÇÃO ---
        System.out.println("\n[ INSERÇÃO ]");
        List<String> alunos = new java.util.ArrayList<>();

        alunos.add("Carlos");
        alunos.add("Ana");
        alunos.add("Beatriz");
        alunos.add("Daniel");
        alunos.add("Ana"); // duplicata permitida

        System.out.println("Alunos adicionados: " + alunos);

        // Inserção em posição específica
        alunos.add(2, "Fernanda");
        System.out.println("Após inserir 'Fernanda' na posição 2: " + alunos);

        // --- BUSCA ---
        System.out.println("\n[ BUSCA ]");
        // Acesso por índice (característica principal do ArrayList)
        System.out.println("Aluno na posição 0: " + alunos.get(0));
        System.out.println("Aluno na posição 3: " + alunos.get(3));

        // Verificar existência
        boolean existe = alunos.contains("Beatriz");
        System.out.println("'Beatriz' está na lista? " + existe);

        // Obter índice de um elemento
        System.out.println("Índice de 'Ana': " + alunos.indexOf("Ana"));
        System.out.println("Último índice de 'Ana': " + alunos.lastIndexOf("Ana"));

        // --- REMOÇÃO ---
        System.out.println("\n[ REMOÇÃO ]");
        alunos.remove("Daniel"); // remove por valor
        System.out.println("Após remover 'Daniel': " + alunos);

        alunos.remove(0); // remove por índice
        System.out.println("Após remover posição 0: " + alunos);

        // --- ITERAÇÃO ---
        System.out.println("\n[ ITERAÇÃO ]");
        System.out.println("Percorrendo com for-each:");
        for (String aluno : alunos) {
            System.out.println("  -> " + aluno);
        }

        // --- COMPORTAMENTO ESPECÍFICO ---
        System.out.println("\n[ COMPORTAMENTO ESPECÍFICO ]");

        // Duplicatas são permitidas
        List<String> comDuplicatas = new java.util.ArrayList<>();
        comDuplicatas.add("Maria");
        comDuplicatas.add("Maria");
        comDuplicatas.add("Maria");
        System.out.println("ArrayList permite duplicatas: " + comDuplicatas);

        // Ordenação com Collections.sort()
        List<Integer> numeros = new java.util.ArrayList<>(List.of(42, 7, 15, 3, 99, 1));
        System.out.println("Antes da ordenação: " + numeros);
        Collections.sort(numeros);
        System.out.println("Após Collections.sort(): " + numeros);

        System.out.println("Tamanho da lista de alunos: " + alunos.size());
    }
}
