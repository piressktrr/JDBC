package org.example.service;

import org.example.dominio.Producer;
import org.example.repository.ProducerRepository;
import org.example.repository.ProducerRepositoryRowSet;

import java.util.List;

public class ProducerServiceRowSet {
    public static List<Producer> findByNameJdbcRowSet(String name) {
        return ProducerRepositoryRowSet.findByNameJdbcRowSet(name);
    }

    public static void updateRSet (Producer producer) {
        ProducerRepositoryRowSet.updateJdbcRowSet(producer);
    }
}
