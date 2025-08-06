package Collections.set.contato;

import java.util.HashSet;
import java.util.Set;

public class AgendaContatos {
    
    private Set<Contato> setContatos;

    public AgendaContatos() {
        this.setContatos = new HashSet<>();
    }

    public void adicionarContatos(String nome, int numero){
        setContatos.add(new Contato(nome, numero));
    }
    
    public void exibirContato(){
        System.out.println(setContatos);
    }

    public Set<Contato> pesquisarPorNome(String nome){
        Set<Contato> setPorNome = new HashSet<>();
        for(Contato c : setContatos){
            if(c.getNome().startsWith(nome)){
                setPorNome.add(c);
            }
        }
        return setPorNome;
    }

    public Contato atualizarNumero(String nome, int numero){
        Contato contatoAtualiado = null;
        for(Contato c : setContatos){
            if(c.getNome().equalsIgnoreCase(nome)){
                c.setNumero(numero);
                contatoAtualiado = c;
                break;
            }
        }
        return contatoAtualiado;
    }

    public static void main(String[] args) {
        AgendaContatos agendaContatos = new AgendaContatos();

        agendaContatos.exibirContato();

        agendaContatos.adicionarContatos("lucas", 1234);
        agendaContatos.adicionarContatos("lucas", 1111);
        agendaContatos.adicionarContatos("leo", 2222);
        agendaContatos.adicionarContatos("maria", 3333);
        agendaContatos.adicionarContatos("jose", 4444);


        agendaContatos.exibirContato();

        agendaContatos.atualizarNumero("lucas", 7777);
        agendaContatos.exibirContato();
    }
    
}
