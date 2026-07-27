package org.example.service;

import org.example.dominio.Producer;
import org.example.repository.ProducerRepository;

import java.util.List;

public class ProducerService {
    public static void save(Producer producer) {
        if (producer == null) {
            throw new NullPointerException("Producer is null");
        }
        ProducerRepository.save(producer);
    }

    public static void delete(Integer id) {
        requireId(id);
        ProducerRepository.delete(id);
    }

    public static void update(Producer producer) {
        requireId(producer.getId());
        ProducerRepository.update(producer);
    }

    public static List<Producer> findAll() {
        return ProducerRepository.findAll();
    }

    public static List<Producer> findByName(String nome) {
        return ProducerRepository.findByName(nome);
    }

    public static void showProducerMetaData() {
        ProducerRepository.showProducerMetaData();
    }

    public static void showDriver() {
        ProducerRepository.showDriverMetaData();
    }

    public static void showTypeScrollWorking() {
        ProducerRepository.showTypeScrollWorking();
    }

    public static List<Producer> findByNameAndUpdateToUpperCase(String nome) {
        return ProducerRepository.findByNameAndUpdateToUpperCase(nome);
    }

    public static List<Producer> findByNamePreparedStatement(String nome) {
        return ProducerRepository.findByNamePreparedStatement(nome);
    }

    public static void updateByPreparedStatement(Producer producer) {
        ProducerRepository.updatePreparedStatement(producer);
    }

    public static void requireId(Integer id) {
        if (id <= 0 || id == null) throw new IllegalArgumentException("ID MINOR THEN 0");
    }

}
