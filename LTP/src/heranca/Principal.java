package heranca;

public class Principal {

    public static void main(String[] args) {

        Professor prof1 = new Professor();
        prof1.setNome("Dr. Carlos");
        prof1.setIdade(45);
        prof1.setFormacao("Doutorado em Computacao");
        prof1.setAreaDeInteresse("Inteligencia Artificial");

        Aluno aluno1 = new Aluno();
        aluno1.setNome("Ana");
        aluno1.setIdade(20);
        aluno1.setCurso("Ciencia da Computacao");
        aluno1.setCr(8.7);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Bruno");
        aluno2.setIdade(22);
        aluno2.setCurso("Engenharia de Software");
        aluno2.setCr(7.9);

        System.out.println(prof1);
        System.out.println(aluno1);
        System.out.println(aluno2);

        System.out.println();

        prof1.seApresentar();
        aluno1.seApresentar();
        aluno2.seApresentar();
    }
}
/*
A herança permite que as classes Prodfessor e Aluno herdem atributos e métodos
da classe Pessoa. Neste programa Professor e Aluno não precisam declarar
os atributos nome e idade, eles o recebem automaticamente da classe Pessoa
usanod o extends.
Por isso na classe principal conseguimos uisar prof1.setNome() ou aluno1.getIdade.
Mesmo que não esteja escrito diretamente na classe professor e aluno, eles são
herdados de pessoa. Ai alem dos atributos herdados, as subclasses adicionam seus
proprios atributos especificos. Professor tem formacao e areaDeINteresse e aluno
curso e cr.
 */
