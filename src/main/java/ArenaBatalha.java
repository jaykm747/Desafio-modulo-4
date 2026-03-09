import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

class Personagem {
    String nome;
    int vida;
    int ataque;
    int defesa;
    int pocao;
    boolean defendendo; // indica se está defendendo neste turno

    public Personagem(String nome, int vida, int ataque, int defesa) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
        this.defesa = defesa;
        this.pocao = 3;
        this.defendendo = false;
    }

    public void atacar(Personagem alvo) {
        int dano = this.ataque - alvo.defesa;
        if (dano < 1) dano = 1; // garante dano mínimo
        System.out.println(this.nome + " ataca " + alvo.nome + " causando " + dano + " de dano!");
        alvo.tomarDano(dano);
    }

    public void defender() {
        this.defesa += 5;
        this.defendendo = true;
        System.out.println(this.nome + " está se defendendo! Defesa aumenta temporariamente.");
    }

    public void tomarDano(int dano) {
        this.vida -= dano;
        if (this.vida < 0) this.vida = 0;
    }

    public boolean estaVivo() {
        return this.vida > 0;
    }

    public void usarPocao() {
        if (pocao > 0) {
            this.vida += 20;
            pocao--;
            System.out.println(this.nome + " usou uma poção e restaurou 20 de vida!");
        } else {
            System.out.println(this.nome + " não tem poções!");
        }
    }

    public void resetDefesa() {
        if (defendendo) {
            this.defesa -= 5;
            this.defendendo = false;
        }
    }
}

class Guerreiro extends Personagem {
    public Guerreiro(String nome) { super(nome, 100, 15, 10); }
}
class Mago extends Personagem {
    public Mago(String nome) { super(nome, 70, 20, 5); }
}
class Arqueiro extends Personagem {
    public Arqueiro(String nome) { super(nome, 80, 18, 7); }
}

public class ArenaBatalha {
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {
        System.out.println("Bem-vindo à Arena de Batalhas!");
        System.out.print("Digite o nome do seu herói: ");
        String nome = sc.nextLine();

        System.out.println("Escolha a classe do seu personagem:");
        System.out.println("1 - Guerreiro  2 - Mago  3 - Arqueiro");
        int classe = 0;
        while (classe < 1 || classe > 3) {
            System.out.print("Opção: "); classe = sc.nextInt();
        }

        Personagem heroi;
        switch (classe) {
            case 1: heroi = new Guerreiro(nome); break;
            case 2: heroi = new Mago(nome); break;
            default: heroi = new Arqueiro(nome); break;
        }

        List<Personagem> inimigos = new ArrayList<>();
        inimigos.add(new Personagem("Goblin", 50, 10, 5));
        inimigos.add(new Personagem("Orc", 80, 12, 6));
        inimigos.add(new Personagem("Troll", 100, 14, 8));

        for (Personagem inimigo : inimigos) {
            System.out.println("\nUm " + inimigo.nome + " aparece!");
            while (heroi.estaVivo() && inimigo.estaVivo()) {
                turnoDoJogador(heroi, inimigo);
                heroi.resetDefesa(); // reseta defesa temporária após inimigo atacar
                if (inimigo.estaVivo()) {
                    turnoDoInimigo(inimigo, heroi);
                    inimigo.resetDefesa(); // reseta defesa temporária do inimigo
                }
            }
            if (!heroi.estaVivo()) { fimDeJogo(false); return; }
            else System.out.println("Você derrotou o " + inimigo.nome + "!");
        }

        fimDeJogo(true);
    }

    static void exibirStatus(Personagem heroi, Personagem inimigo) {
        System.out.println("\n=== STATUS ===");
        System.out.println(heroi.nome + " - Vida: " + heroi.vida + " | Poções: " + heroi.pocao);
        System.out.println(inimigo.nome + " - Vida: " + inimigo.vida);
        System.out.println("==============");
    }

    static void turnoDoJogador(Personagem heroi, Personagem inimigo) {
        exibirStatus(heroi, inimigo);
        System.out.println("\nEscolha sua ação: 1-Atacar  2-Defender  3-Poção");
        int acao = 0;
        while (acao < 1 || acao > 3) { System.out.print("Opção: "); acao = sc.nextInt(); }
        switch (acao) {
            case 1: heroi.atacar(inimigo); break;
            case 2: heroi.defender(); break;
            case 3: heroi.usarPocao(); break;
        }
    }

    static void turnoDoInimigo(Personagem inimigo, Personagem heroi) {
        int acao = rand.nextInt(10);
        if (acao < 7) inimigo.atacar(heroi);
        else inimigo.defender();
    }

    static void fimDeJogo(boolean vitoria) {
        if (vitoria) System.out.println("\nParabéns! Você venceu todas as batalhas!");
        else System.out.println("\nVocê foi derrotado. Fim de jogo!");
    }
}
