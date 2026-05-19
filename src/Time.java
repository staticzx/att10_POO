// Nome: Joao Vitor da Mata
// Matrícula: 1261930137

public class Time {

    String nome;
    String cidade;
    int titulos;
    Jogador artilheiro;
    Jogador goleiro;

    void apresentarTime() {

        System.out.println("⚽ " + nome
                + " — "
                + cidade
                + " | Títulos: "
                + titulos);
    }

    void exibirDestaques() {

        System.out.print("Artilheiro: ");
        artilheiro.exibirJogador();

        System.out.print("Goleiro: ");
        goleiro.exibirJogador();
    }

    void ganharTitulo(String nomeTitulo) {

        titulos++;

        System.out.println("🏆 "
                + nome
                + " conquistou a "
                + nomeTitulo
                + "! Agora com "
                + titulos
                + " títulos!");
    }
}