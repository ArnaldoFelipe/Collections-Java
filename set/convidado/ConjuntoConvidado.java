package Collections.set.convidado;

import java.util.HashSet;
import java.util.Set;

public class ConjuntoConvidado {
    private Set<Convidado> setConvidados;

    public ConjuntoConvidado() {
        this.setConvidados = new HashSet<>();
    }

    public void adicionarConvidado(String nome, int codigo){
        setConvidados.add(new Convidado(nome, codigo));
    }

    public void removerConvidadoPorCodigo(int codigo){
        Convidado convidadoParaRemover = null;
        for(Convidado c : setConvidados){
            if(c.getCodigo() == codigo){
                convidadoParaRemover = c;
                break;
            }
        }
        setConvidados.remove(convidadoParaRemover);
    }

    public int contarConvidados(){
        return setConvidados.size();
    }

    public void exibirConvidados(){
        System.out.println(setConvidados);
    }

    public static void main(String[] args) {
        ConjuntoConvidado conjuntoConvidado = new ConjuntoConvidado();
        System.out.println("existem: " + conjuntoConvidado.contarConvidados() + " convidados dento do nosso set de convidados");

        System.out.println("=====================");

        conjuntoConvidado.adicionarConvidado("maria", 1);
        conjuntoConvidado.adicionarConvidado("maria", 1);
        conjuntoConvidado.adicionarConvidado("maria", 2);
        conjuntoConvidado.adicionarConvidado("joao", 3);
        conjuntoConvidado.adicionarConvidado("jose", 4);
        conjuntoConvidado.adicionarConvidado("claudia", 5);

        System.out.println("existem: " + conjuntoConvidado.contarConvidados() + " convidados dento do nosso set de convidados");
        System.out.println("=========================");

        conjuntoConvidado.exibirConvidados();
        System.out.println("===========================");

        conjuntoConvidado.removerConvidadoPorCodigo(1);
        System.out.println("existem: " + conjuntoConvidado.contarConvidados() + " dento do nosso set de convidados");
        System.out.println("==========================");

        conjuntoConvidado.exibirConvidados();

    }
}
