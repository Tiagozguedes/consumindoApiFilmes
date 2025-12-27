package br.com.alura.screenmatch.excessao;
//Criamos uma classe para um erro específico nosso

public class ErroDeConversaoDeAno extends RuntimeException {
    private String mensagem; //Mensagem personalizada que nós adicionamos na excessão em titúlo

    public ErroDeConversaoDeAno(String mensagem) {
        this.mensagem = mensagem;
    }

    public String getMensagem() {
        return this.mensagem;
    }
}
