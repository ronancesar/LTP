package heranca;

public class Professor extends Pessoa {
    private String formacao;
    private String areaDeInteresse;

    public String getFormacao() {
        return formacao;
    }

    public void setFormacao(String formacao) {
        this.formacao = formacao;
    }

    public String getAreaDeInteresse() {
        return areaDeInteresse;
    }

    public void setAreaDeInteresse(String areaDeInteresse) {
        this.areaDeInteresse = areaDeInteresse;
    }

    @Override
    public String toString() {
        return "Professor [Nome=" + nome + ", Idade=" + idade +
                ", Formacao=" + formacao + ", Area=" + areaDeInteresse + "]";
    }
}