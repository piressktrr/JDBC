package org.crud.service;

import org.crud.domain.Produtor;
import org.crud.repository.ProdutorRepository;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ProdutorService {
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
        System.out.println("Digite o nome do produtor (ou nenhum para mostrar todos): ");
        String nome = sc.nextLine();
        List<Produtor> produtores = ProdutorRepository.findByName(nome);
        produtores
                .stream()
                .map(produtor -> "Nome: " + produtor.getNome() + " - ID: " + produtor.getId())
                .forEachOrdered(System.out::println);

    }

    private static void save() {
        System.out.println("Digite o nome do produtor que você quer salvar!");
        String nome = sc.nextLine();
        ProdutorRepository.save(Produtor.builder().nome(nome).build());
    }

    private static void delete() {
        System.out.println("Digite o id do produtor que você quer deletar! (tem que ser maior igual a 1!)");
        int id = 0;
        while (id <= 0) id = Integer.parseInt(sc.next());
        System.out.println("Você tem certeza? S/N");
        String r = sc.next();
        if (r.equalsIgnoreCase("s")) {
            ProdutorRepository.delete(id);
        }
    }
    private static void update() {
        System.out.println("Digite o id que você quer atualizar! (tem que ser maior igual a 1!)");
        Optional<Produtor> produtor = ProdutorRepository.findById(Integer.parseInt(sc.nextLine()));
        if (produtor.isEmpty()) {
            System.out.println("Produtor não encontrado");
            return;
        }
        Produtor produtorDB = produtor.get();
        System.out.println("Produtor encontrado - " + produtorDB);
        System.out.println("Digite o NOVO nome de PRODUTOR que você ira por! (ou enter para manter)");
        String nome = sc.nextLine();
        nome = nome.isEmpty() ? produtorDB.getNome() : nome;
        ProdutorRepository.update(Produtor.builder().id(produtorDB.getId()).nome(nome).build());

    }

}
