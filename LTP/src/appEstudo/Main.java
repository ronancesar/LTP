package appEstudo;

public class Main {
    public static void main(String[] args) {

        Materia materia = new Materia();
        materia.setNome("Programacao Orientada a Objetos");
        materia.setNota(10.0);

        Tarefa t1 = new Tarefa();
        t1.setDescricao("Fazer Exercicio 1");
        t1.setExecutado(true);

        Tarefa t2 = new Tarefa();
        t2.setDescricao("Estudar Composicao");
        t2.setExecutado(true);

        Tarefa t3 = new Tarefa();
        t3.setDescricao("Fazer Exercicio 2");
        t3.setExecutado(false);

        Tarefa t4 = new Tarefa();
        t4.setDescricao("Estudar Heranca");
        t4.setExecutado(false);

        Tarefa t5 = new Tarefa();
        t5.setDescricao("Revisar UML");
        t5.setExecutado(false);

        Tarefa t6 = new Tarefa();
        t6.setDescricao("Enviar atividade");
        t6.setExecutado(false);

        materia.setTarefa1(t1);
        materia.setTarefa2(t2);
        materia.setTarefa3(t3);
        materia.setTarefa4(t4);
        materia.setTarefa5(t5);
        materia.setTarefa6(t6);

        materia.imprimirAs6Tarefas();
    }
}

/* o progrma AppEstudo inicia o metodo main, primeiro ele cria os 6 objetos e define suas
descrições e os status de execução, usando os metodos set. Depois cria o objeto da classe materia.
Depois coloca os 6 objetos ao campo tarefa do tarefa 1 ao tarfea6, Ai depois chama o método imprimirAs6Tarefas
Este método, por sua vez acessa cada um dos seus objetos tarefa e imprime a descrição e status de execução
de cada um.
 */
