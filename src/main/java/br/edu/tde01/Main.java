package br.edu.tde01;

import br.edu.tde01.cenario.SistemaCadastroAlunos;

/**
 * TDE 01 - Estrutura de Dados com Java Collections
 *
 * Parte 2 - Implementação Prática: demos isoladas de cada estrutura
 * Parte 3 - Validação do Aprendizado: cenário prático integrado
 */
public class Main {

    public static void main(String[] args) {

        // ── PARTE 2: Demos isoladas de cada estrutura ──────────────────────
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║  TDE 01 - Java Collections Framework     ║");
        System.out.println("║  Parte 2 - Implementação Prática         ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();

        ArrayList.executar();
        System.out.println();

        LinkedList.executar();
        System.out.println();

        HashSet.executar();
        System.out.println();

        TreeSet.executar();
        System.out.println();

        HashMap.executar();
        System.out.println();

        TreeMap.executar();

        System.out.println();
        System.out.println("========================================");
        System.out.println("   Parte 2 concluída!                   ");
        System.out.println("========================================");

        // ── PARTE 3: Cenário prático integrado ─────────────────────────────
        System.out.println();
        SistemaCadastroAlunos.executar();

        System.out.println();
        System.out.println("========================================");
        System.out.println("   TDE 01 concluído com sucesso!        ");
        System.out.println("========================================");
    }
}
