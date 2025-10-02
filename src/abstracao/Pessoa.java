package abstracao;

public interface Pessoa {

    String getNome();
    void setNome(String nome);
    String getDocumento();
    void setDocumento(String documento);
}

//Todas as classes que implementarem a interface Pessoa, obrigatóriamente tem que ter nome e documento.
// Por isso que ela é um contrato, pois estabelece uma coisa não pode ser diferente, que não pode ser modificado.


//Abstração:
/*Conceito: Abstração envolve a criação de classes que representam  entidades do mundo real com suas propriedades e comportamentos mais relevantes,
ignorando os detalhes que não são importantes para o contexto específico.

Objetivo: Simplificar a complexidade do sistema, tornando mais fácil para desenvolvedores entenderem e utilizarem os objetos sem se preocupar com os detalhes internos.

identificação dos aspectos essenciais: Determine quais atributos e métodos são relevantes para entidade que você está modelando.
*/

