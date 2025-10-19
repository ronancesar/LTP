package appEstudo;

public class Materia {
    private String nome;
    private Double nota;
    private Tarefa tarefa1;
    private Tarefa tarefa2;
    private Tarefa tarefa3;
    private Tarefa tarefa4;
    private Tarefa tarefa5;
    private Tarefa tarefa6;

    public void imprimirAs6Tarefas() {
        System.out.println("--- Tarefas da Materia: " + this.nome + " ---");
        if (tarefa1 != null) {
            System.out.println("1: " + tarefa1.getDescricao() + " - Executado: " + tarefa1.getExecutado());
        }
        if (tarefa2 != null) {
            System.out.println("2: " + tarefa2.getDescricao() + " - Executado: " + tarefa2.getExecutado());
        }
        if (tarefa3 != null) {
            System.out.println("3: " + tarefa3.getDescricao() + " - Executado: " + tarefa3.getExecutado());
        }
        if (tarefa4 != null) {
            System.out.println("4: " + tarefa4.getDescricao() + " - Executado: " + tarefa4.getExecutado());
        }
        if (tarefa5 != null) {
            System.out.println("5: " + tarefa5.getDescricao() + " - Executado: " + tarefa5.getExecutado());
        }
        if (tarefa6 != null) {
            System.out.println("6: " + tarefa6.getDescricao() + " - Executado: " + tarefa6.getExecutado());
        }
        System.out.println();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }

    public Tarefa getTarefa1() {
        return tarefa1;
    }

    public void setTarefa1(Tarefa tarefa1) {
        this.tarefa1 = tarefa1;
    }

    public Tarefa getTarefa2() {
        return tarefa2;
    }

    public void setTarefa2(Tarefa tarefa2) {
        this.tarefa2 = tarefa2;
    }

    public Tarefa getTarefa3() {
        return tarefa3;
    }

    public void setTarefa3(Tarefa tarefa3) {
        this.tarefa3 = tarefa3;
    }

    public Tarefa getTarefa4() {
        return tarefa4;
    }

    public void setTarefa4(Tarefa tarefa4) {
        this.tarefa4 = tarefa4;
    }

    public Tarefa getTarefa5() {
        return tarefa5;
    }

    public void setTarefa5(Tarefa tarefa5) {
        this.tarefa5 = tarefa5;
    }

    public Tarefa getTarefa6() {
        return tarefa6;
    }

    public void setTarefa6(Tarefa tarefa6) {
        this.tarefa6 = tarefa6;
    }
}
