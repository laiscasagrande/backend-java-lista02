package org.example;
import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Exercicio01();
        //Exercicio02();
        //Exercicio03();
    }

    public static void Exercicio01() {
        String[] caracteresAlfaNumericos = {"0", "a", "@", "#", "5", "_", "8", "9", "!", "1"};
        String[] caracteresSorteados = new String[8];

        Random geradorSenha = new Random();

        for (int i = 0; i < caracteresSorteados.length; i++){
            int index = geradorSenha.nextInt(caracteresAlfaNumericos.length);
            caracteresSorteados[i] = caracteresAlfaNumericos[index];
        }

        System.out.print("Senha gerada: ");
        for (String c : caracteresSorteados) {
            System.out.print(c);
        }

    }

    public static void Exercicio02() {
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<String> sobrenomes = new ArrayList<>();
        ArrayList<String> posicoes = new ArrayList<>();
        ArrayList<String> times = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);
        Random geradorJogador = new Random();
        String parar = "";
        String valorInseridoArrayNomes = "";
        String valorInseridoArraySobrenomes = "";
        String valorInseridoArrayPosicoes = "";
        String valorInseridoArrayTimes = "";

        while (!parar.equals("0")){
            System.out.print("Digite um nome: ");
            valorInseridoArrayNomes = scanner.nextLine();
            nomes.add(valorInseridoArrayNomes);

            System.out.print("Digite um sobrenome: ");
            valorInseridoArraySobrenomes = scanner.nextLine();
            sobrenomes.add(valorInseridoArraySobrenomes);

            System.out.print("Digite uma posição: ");
            valorInseridoArrayPosicoes = scanner.nextLine();
            posicoes.add(valorInseridoArrayPosicoes);

            System.out.print("Digite um time: ");
            valorInseridoArrayTimes = scanner.nextLine();
            times.add(valorInseridoArrayTimes);

            System.out.print("Dejesa parar? Caso deseje parar, digite 0. ");
            parar = scanner.nextLine();
        }

        System.out.println(nomes);
        System.out.println(sobrenomes);
        System.out.println(posicoes);
        System.out.println(times);

        int nome = geradorJogador.nextInt(nomes.size());
        int sobrenome = geradorJogador.nextInt(sobrenomes.size());
        int posicao = geradorJogador.nextInt(posicoes.size());
        int time = geradorJogador.nextInt(times.size());
        int idade = geradorJogador.nextInt(23) + 18;

        String nomesAleatorios = nomes.get(nome);
        String sobrenomesAleatorios = sobrenomes.get(sobrenome);
        String timesAleatorios = times.get(time);
        String posicoesAleatorios =  posicoes.get(posicao);

        System.out.println(nomesAleatorios + " " + sobrenomesAleatorios + " é um futebolista brasileiro de " + idade + " anos que atua como " + posicoesAleatorios + ". Atualmente defende o " + timesAleatorios + ".");
    }

    public static void Exercicio03() {
        ArrayList<String> nomesPokemon = new ArrayList<>();
        ArrayList<String> tiposPokemon = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);
        Random PokemonAleatorio = new Random();

        String nomePokemon = "";
        String tipoPokemon = "";

        System.out.print("Quantos pokemons você deseja gerar? ");
        int quantidadePokemonDesejada = scanner.nextInt();
        scanner.nextLine();

        while (nomesPokemon.size() < quantidadePokemonDesejada){
            System.out.print("Digite o nome do pokemon: ");
            nomePokemon = scanner.nextLine();
            nomesPokemon.add(nomePokemon);

            System.out.print("Digite o tipo do pokemon: ");
            tipoPokemon = scanner.nextLine();
            tiposPokemon.add(tipoPokemon);
        }

        int nome = PokemonAleatorio.nextInt(nomesPokemon.size());
        int tipo = PokemonAleatorio.nextInt(tiposPokemon.size());
        int nivel = PokemonAleatorio.nextInt(100) + 1;

        String nomeGeradoAleatoriamente = nomesPokemon.get(nome);
        String tipoGeradoAleatoriamente = tiposPokemon.get(tipo);

        System.out.println(nomeGeradoAleatoriamente + " é um Pokémon do tipo " + tipoGeradoAleatoriamente + " de nível " + nivel);
    }
}
