package br.edu.tde01.cenario;

/**
 * Representa um aluno cadastrado no sistema acadêmico.
 *
 * Implementa Comparable para permitir ordenação natural por nome,
 * necessário para uso em TreeSet e TreeMap sem Comparator externo.
 *
 * Sobrescreve equals e hashCode com base na matrícula, garantindo que
 * HashSet e HashMap identifiquem corretamente alunos duplicados.
 */
public class Aluno implements Comparable<Aluno> {

    private final String matricula;
    private final String nome;
    private final String curso;
    private double nota;
    private int idade;

    public Aluno(String matricula, String nome, String curso, double nota, int idade) {
        this.matricula = matricula;
        this.nome = nome;
        this.curso = curso;
        this.nota = nota;
        this.idade = idade;
    }

    public String getMatricula() { return matricula; }
    public String getNome()      { return nome; }
    public String getCurso()     { return curso; }
    public double getNota()      { return nota; }
    public int getIdade()        { return idade; }

    public void setNota(double nota)   { this.nota = nota; }
    public void setIdade(int idade)    { this.idade = idade; }

    /**
     * Ordenação natural pelo nome do aluno (usado pelo TreeSet/TreeMap).
     */
    @Override
    public int compareTo(Aluno outro) {
        return this.nome.compareTo(outro.nome);
    }

    /**
     * Dois alunos são iguais se tiverem a mesma matrícula.
     * Importante para HashSet não aceitar duplicatas por matrícula.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Aluno outro)) return false;
        return this.matricula.equals(outro.matricula);
    }

    @Override
    public int hashCode() {
        return matricula.hashCode();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - Nota: %.2f (idade: %d)", matricula, nome, nota, idade);
    }
}
