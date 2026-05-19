// Nome: Joao Vitor da Mata
// Matrícula: 1261930137

public class Jogador {

    String nome;
    String posicao;
    int numeroCamisa;
    int gols;

    void marcarGol() {

        gols++;

        System.out.println("GOOOOL! "
                + nome
                + " marcou! Total: "
                + gols
                + " gols.");
    }

    void exibirJogador() {

        System.out.println(nome
                + " | Camisa "
                + numeroCamisa
                + " | Gols: "
                + gols);
    }
}