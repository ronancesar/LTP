package heranca;

public class Aluno extends Pessoa {
    private String curso;
    private double cr;

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public double getCr() {
        return cr;
    }

    public void setCr(double cr) {
        this.cr = cr;
    }

    @Override
    public String toString() {
        return "Aluno [Nome=" + nome + ", Idade=" + idade +
                ", Curso=" + curso + ", CR=" + cr + "]";
    }
}
