package Collections.list.Tarefas;

import java.util.ArrayList;
import java.util.List;

public class ListaTarefa {

    private List<Tarefa> tarefaList;

    public ListaTarefa() {
        this.tarefaList = new ArrayList<>();
    }

    public void adicionarTarefa(String descricao){
        tarefaList.add(new Tarefa(descricao));
    }

    public void removerTarefa(String descricao){
        tarefaList.removeIf(t -> t.getDescricao().equalsIgnoreCase(descricao));
    }

    public int obterNumeroTotalTarefas(){
        return tarefaList.size();
    }

    public void obterDescricoesTarefa(){
        System.out.println(tarefaList);
    }

    

    

    public static void main(String[] args) {

        ListaTarefa listaTarefa = new ListaTarefa();
        
        System.out.println("o numero total de elementos na lista é de: " + listaTarefa.obterNumeroTotalTarefas());

        listaTarefa.adicionarTarefa("correr");
        listaTarefa.adicionarTarefa("correr");
        listaTarefa.adicionarTarefa("pular");
        listaTarefa.adicionarTarefa("comer");
        listaTarefa.adicionarTarefa("nadar");
        listaTarefa.obterNumeroTotalTarefas();

        System.out.println("as tarefas que existem na lista sao: ");
        listaTarefa.obterDescricoesTarefa();

        System.out.println("o numero total de elementos na lista é de: " + listaTarefa.obterNumeroTotalTarefas());

        listaTarefa.removerTarefa("correr");

        System.out.println("o numero total de elementos na lista é de: " + listaTarefa.obterNumeroTotalTarefas());

        System.out.println("as tarefas que existem na lista sao: ");
        listaTarefa.obterDescricoesTarefa();

    }
}
