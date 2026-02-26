package com.lucasbmees.api_frases.main;

import com.lucasbmees.api_frases.model.Frase;
import com.lucasbmees.api_frases.repository.FraseRepository;

import java.util.Scanner;

public class Main {
    private Scanner scanner;
    private FraseRepository fraseRepository;

    public Main(FraseRepository fraseRepository){
        this.scanner = new Scanner(System.in);
        this.fraseRepository = fraseRepository;
    }
    public void exibirMenu() {
        var continuar = true;
        while (continuar) {
            System.out.println("Bem-vindo à aplicação de cadastro de frases!");
            System.out.println("1 - Cadastrar Frase");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            String input = scanner.nextLine();
            int escolhaUsuario;
            try {
                escolhaUsuario = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite um número.");
                continue;
            }

            switch (escolhaUsuario) {
                case 1:
                    cadastrarFrase();
                    break;
                case 0:
                    continuar = false;
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private void cadastrarFrase() {
        scanner.nextLine();
        System.out.println("Digite o titulo da obra:");
        var nomeObra = scanner.nextLine();
        System.out.println("Digite a frase: ");
        var citacao = scanner.nextLine();
        System.out.println("Digite o autor da frase: ");
        var autor = scanner.nextLine();
        System.out.println("Digite a url do poster: ");
        var urlPoster = scanner.nextLine();
        Frase frase = new Frase(nomeObra, citacao, autor, urlPoster);
        fraseRepository.save(frase);
    }
}
