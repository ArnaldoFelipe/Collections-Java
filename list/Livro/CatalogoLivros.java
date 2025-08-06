package Collections.list.Livro;

import java.util.ArrayList;
import java.util.List;

public class CatalogoLivros {
     private List<Livro> Livrolist;

     public CatalogoLivros() {
        this.Livrolist = new ArrayList<>();
     }

     public void adicionarLivro(String titulo, String autor, int ano){
        Livrolist.add(new Livro(titulo, autor, ano));
     }

     public List<Livro> pesquisarPorAutor(String autor){
        List<Livro> LivrosAutor = new ArrayList<>();

        if(!Livrolist.isEmpty()){
            for(Livro l : Livrolist){
                if(l.getAutor().equalsIgnoreCase(autor)){
                    LivrosAutor.add(l);
                }
            }
        }
        return LivrosAutor;
     }

     public List<Livro> pesquuisarPorIntervaloAno(int anoInicial, int anoFinal){
        List<Livro> LivrosIntervaloAnos = new ArrayList<>();

        if(!Livrolist.isEmpty()){
            for(Livro l : Livrolist){
                if(l.getAno() >= anoInicial && l.getAno() <= anoFinal){
                    LivrosIntervaloAnos.add(l);
                }
            }
        }
        return LivrosIntervaloAnos;
     }

     public Livro buscarLivroTitulo(String titulo){
        Livro livroTitulo = null;
        if(!Livrolist.isEmpty()){
            for(Livro l : Livrolist){
                if(l.getTitulo().equalsIgnoreCase(titulo)){
                    livroTitulo = l;
                    break;
                }
            }
        }
        return livroTitulo;
     }

     public static void main(String[] args) {
    // Criando uma instância do catálogo de livros
    CatalogoLivros catalogoLivros = new CatalogoLivros();

    // Adicionando livros ao catálogo
    catalogoLivros.adicionarLivro("Microsserviços Prontos Para a Produção", "Susan J. Fowler", 2017);
    catalogoLivros.adicionarLivro("Java Guia do Programador", "Peter Jandl Junior", 2021);
    catalogoLivros.adicionarLivro("Código Limpo", "Robert C. Martin", 2009);
    catalogoLivros.adicionarLivro("O Codificador Limpo", "Robert C. Martin", 2012);

    // Exibindo livros pelo mesmo autor
    System.out.println(catalogoLivros.pesquisarPorAutor("Robert C. Martin"));

    // Exibindo livros pelo mesmo autor (caso em que não há livros de um autor específico)
    System.out.println(catalogoLivros.pesquisarPorAutor("Autor Inexistente"));

    // Exibindo livros dentro de um intervalo de anos
    System.out.println(catalogoLivros.pesquuisarPorIntervaloAno(2010, 2022));

    // Exibindo livros dentro de um intervalo de anos (caso em que não há livros no intervalo)
    System.out.println(catalogoLivros.pesquuisarPorIntervaloAno(2025, 2030));

    // Exibindo livros por título
    System.out.println(catalogoLivros.buscarLivroTitulo("Java Guia do Programador"));

    // Exibindo livros por título (caso em que não há livros com o título especificado)
    System.out.println(catalogoLivros.buscarLivroTitulo("Título Inexistente"));
  }
}
