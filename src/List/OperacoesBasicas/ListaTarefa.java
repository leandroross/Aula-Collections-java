package List.OperacoesBasicas;
import java.util.ArrayList;
import java.util.List;

public class ListaTarefa {
    //Atributo
    private List<Tarefa> tarefaList;

    //criando o construtor para que sempre que chamarmos um objeto do tipo tarefa
    //nós já criarmos uma List vazia.
    public ListaTarefa() {
        this.tarefaList = new ArrayList<>();
    }

    //Metodo para adicionar Tarefa
    public void adicionarTarefa(String descricao){
        tarefaList.add(new Tarefa(descricao));
    }

    //Metodo para remover Tarefa
    public void removerTarefa(String descricao){
        List<Tarefa>tarefasParaRemover = new ArrayList<>();
        for(Tarefa t : tarefaList){
            if(t.getDescricao().equalsIgnoreCase(descricao)){
                tarefasParaRemover.add(t);
            }
        }
        tarefaList.removeAll(tarefasParaRemover);
    }

    //Metodo para obter a quantidade total de tarefas
    public int obterNumeroTotalTarefas(){
        return tarefaList.size();
    }

    //Metodo para obter a descrição das tarefas
    public void obterDescricoesTarefas(){
        System.out.println(tarefaList);
    }

    public static void main(String[] args) {
        ListaTarefa listaTarefa = new ListaTarefa();

        System.out.println("O numero total de tareas na lista é: " + listaTarefa.obterNumeroTotalTarefas());

        listaTarefa.adicionarTarefa("tarefa 1");
        listaTarefa.adicionarTarefa("tarefa 1");
        listaTarefa.adicionarTarefa("tarefa 2");
        System.out.println("O numero total de tareas na lista é: " + listaTarefa.obterNumeroTotalTarefas());

        listaTarefa.removerTarefa("tarefa 1");
        System.out.println("O numero total de tareas na lista é: " + listaTarefa.obterNumeroTotalTarefas());

        //Testando obter descrição
        listaTarefa.obterDescricoesTarefas();
    }
}
