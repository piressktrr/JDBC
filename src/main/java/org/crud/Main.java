package org.crud;

import org.crud.service.AnimeService;
import org.crud.service.ProdutorService;

import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static int num;

    static void main() {
        while (true){
            menu();
            num = Integer.parseInt(sc.nextLine());
            if (num <= 0) break;
            switch (num){
                case 1:
                    menuProdutores();
                    num = Integer.parseInt(sc.nextLine());
                    if (num == 9) break;
                    ProdutorService.buildMenu(num);
                    System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
                case 2:
                    menuAnime();
                    num = Integer.parseInt(sc.nextLine());
                    if (num == 9) break;
                    AnimeService.buildMenu(num);
                    System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
            }
        }
    }

    private static void menu(){
        System.out.println("Selecione o menu abaixo");
        System.out.println("1. Produtores");
        System.out.println("2. Animes");
        System.out.println("0. Sair");
    }

    private  static void menuProdutores(){
        System.out.println("Digite os numeros relacionados as opções abaixo para seleciona-las");
        System.out.println("-=-SISTEMA DE CADASTRO, LEITURA, ATUALIZAÇÃO E REMOÇÃO DE PRODUTORES-=-");
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("1.   Buscar por nome ou todos");
        System.out.println("2.   Salvar");
        System.out.println("3.   Deletar");
        System.out.println("4.   Atualizar");
        System.out.println("9.   Sair");
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
    }

    private  static void menuAnime() {
        System.out.println("Digite os numeros relacionados as opções abaixo para seleciona-las");
        System.out.println("-=-SISTEMA DE CADASTRO, LEITURA, ATUALIZAÇÃO E REMOÇÃO DE ANIMES-=-");
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("1.  Buscar por nome ou todos");
        System.out.println("2.  Salvar");
        System.out.println("3.  Deletar");
        System.out.println("4.  Atualizar");
        System.out.println("9.  Sair");
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");

    }
}
