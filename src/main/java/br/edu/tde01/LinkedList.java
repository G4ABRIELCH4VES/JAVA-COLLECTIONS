package br.edu.tde01;

/**
 * Demonstração do LinkedList
 *
 * LinkedList é baseada em lista duplamente encadeada. Cada nó aponta para
 * o anterior e para o próximo. É eficiente para inserções e remoções nas
 * extremidades, e também funciona como fila (Queue) e pilha (Deque).
 */
public class LinkedList {

    public static void executar() {
        System.out.println("========================================");
        System.out.println("         DEMO: LinkedList               ");
        System.out.println("========================================");

        // --- INSERÇÃO ---
        System.out.println("\n[ INSERÇÃO ]");
        java.util.LinkedList<String> tarefas = new java.util.LinkedList<>();

        tarefas.add("Revisar conteúdo");
        tarefas.add("Fazer exercícios");
        tarefas.add("Assistir aula gravada");

        System.out.println("Tarefas iniciais: " + tarefas);

        // Inserção no início e no fim (comportamento específico da LinkedList)
        tarefas.addFirst("Estudar teoria");
        tarefas.addLast("Entregar trabalho");
        System.out.println("Após addFirst e addLast: " + tarefas);

        // Inserção em posição específica
        tarefas.add(2, "Fazer anotações");
        System.out.println("Após inserir na posição 2: " + tarefas);

        // --- BUSCA ---
        System.out.println("\n[ BUSCA ]");
        System.out.println("Primeira tarefa (peekFirst): " + tarefas.peekFirst());
        System.out.println("Última tarefa (peekLast): " + tarefas.peekLast());
        System.out.println("Tarefa na posição 1: " + tarefas.get(1));
        System.out.println("Contém 'Fazer exercícios'? " + tarefas.contains("Fazer exercícios"));

        // --- REMOÇÃO ---
        System.out.println("\n[ REMOÇÃO ]");
        String removida = tarefas.removeFirst();
        System.out.println("Removida do início: " + removida);

        String removidaFim = tarefas.removeLast();
        System.out.println("Removida do fim: " + removidaFim);

        tarefas.remove("Fazer anotações");
        System.out.println("Após remover 'Fazer anotações': " + tarefas);

        // --- ITERAÇÃO ---
        System.out.println("\n[ ITERAÇÃO ]");
        System.out.println("Percorrendo com for-each:");
        for (String tarefa : tarefas) {
            System.out.println("  -> " + tarefa);
        }

        // --- COMPORTAMENTO ESPECÍFICO ---
        System.out.println("\n[ COMPORTAMENTO ESPECÍFICO - USO COMO FILA (FIFO) ]");
        java.util.LinkedList<String> fila = new java.util.LinkedList<>();
        fila.offer("Cliente 1");
        fila.offer("Cliente 2");
        fila.offer("Cliente 3");

        System.out.println("Fila de atendimento: " + fila);
        System.out.println("Atendendo: " + fila.poll()); // remove o primeiro
        System.out.println("Atendendo: " + fila.poll());
        System.out.println("Fila restante: " + fila);

        System.out.println("\n[ COMPORTAMENTO ESPECÍFICO - USO COMO PILHA (LIFO) ]");
        java.util.LinkedList<String> pilha = new java.util.LinkedList<>();
        pilha.push("Página 1");
        pilha.push("Página 2");
        pilha.push("Página 3");

        System.out.println("Histórico de navegação: " + pilha);
        System.out.println("Voltar: " + pilha.pop()); // remove o topo
        System.out.println("Histórico restante: " + pilha);
    }
}
