package Collections.map.contato;

import java.util.HashMap;
import java.util.Map;

public class AgendaContatos {
    private Map<String, Integer> agendaContatosMap;

    public AgendaContatos() {
        agendaContatosMap = new HashMap<>();
    }

    public void adicionarContato(String nome, int numero){
        agendaContatosMap.put(nome, numero);
    }

    public void removerContato(String nome){
        if(!agendaContatosMap.isEmpty()){
            agendaContatosMap.remove(nome);
        }
    }

    public void exbirContatos(){
        System.out.println(agendaContatosMap);
    }

    public Integer pesquisarPorNome(String nome){
        Integer numeroPorNome = null;
        if(!agendaContatosMap.isEmpty()){
            numeroPorNome = agendaContatosMap.get(nome);
        }
        return numeroPorNome;
    }

    public static void main(String[] args) {
        AgendaContatos agendaContatos = new AgendaContatos();

        agendaContatos.adicionarContato("lucas", 1234);
        agendaContatos.adicionarContato("lucas", 1111);
        agendaContatos.adicionarContato("leo", 2222);
        agendaContatos.adicionarContato("maria", 3333);
        agendaContatos.adicionarContato("jose", 4444);

        agendaContatos.exbirContatos();

        System.out.println(agendaContatos.pesquisarPorNome("lucas"));

        agendaContatos.removerContato("lucas");

        agendaContatos.exbirContatos();

    }
}
