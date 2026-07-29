package org.crud.service;

import org.crud.domain.Anime;
import org.crud.domain.Produtor;
import org.crud.repository.AnimeRepository;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class AnimeService {
    private static Scanner sc = new Scanner(System.in);

    public static void buildMenu(int num) {
        switch (num) {
            case 1 -> findByName();
            case 2 -> save();
            case 3 -> delete();
            case 4 -> update();
            default -> throw new IllegalArgumentException("não é uma opção valida");
        }
    }

    private static void findByName() {
        System.out.println("Digite o nome do Anime (ou nenhum para mostrar todos): ");
        String nome = sc.nextLine();
        List<Anime> Animees = AnimeRepository.findByName(nome);
        Animees
                .stream()
                .map(Anime -> "ID: "+ Anime.getId() +"- NOME: " + Anime.getNome() + " - EPISODES: " + Anime.getEpisodes() +
                        " - PRODUTOR:" + Anime.getProdutor().getNome())
                .forEachOrdered(System.out::println);


    }

    private static void save() {
        System.out.println("Digite o nome do Anime que você quer salvar!");
        String nome = sc.nextLine();
        System.out.println("Digite a quantidade de episódios!");
        int ep = Integer.parseInt(sc.nextLine());
        System.out.println("Digite o id do produtor!");
        int produtorID = Integer.parseInt(sc.nextLine());
        AnimeRepository.save(Anime.builder()
                .nome(nome)
                .episodes(ep)
                .produtor(Produtor.builder().id(produtorID).build())
                .build());
    }

    private static void delete() {
        System.out.println("Digite o id do Anime que você quer deletar! (tem que ser maior igual a 1!)");
        int id = 0;
        while (id <= 0) id = Integer.parseInt(sc.next());
        System.out.println("Você tem certeza? S/N");
        String r = sc.next();
        if (r.equalsIgnoreCase("s")) {
            AnimeRepository.delete(id);
        }
    }
    private static void update() {
        Optional<Anime> AnimeOpt = AnimeRepository.findById(Integer.parseInt(sc.nextLine()));
        if (AnimeOpt.isEmpty()) {
            System.out.println("Anime não encontrado");
            return;
        }

        Anime AnimeDB = AnimeOpt.get();
        System.out.println("Digite o NOVO NOME do ANIME que você ira por! (ou enter para manter)");
        String nome = sc.nextLine();
        nome = nome.isEmpty() ? AnimeDB.getNome() : nome;


        System.out.println("Anime encontrado - " + AnimeDB);
        System.out.println("Digite o NOVO numero de EPISODIO do ANIME que você ira por! (ou enter para manter)");
        Integer ep = Integer.parseInt(sc.nextLine());

        AnimeRepository.update(Anime.builder().id(AnimeDB.getId()).nome(nome).episodes(ep).build());

    }

}
