package org.example.test;

import lombok.extern.log4j.Log4j2;
import org.example.ConnectionFactory;
import org.example.dominio.Producer;
import org.example.repository.ProducerRepository;

@Log4j2
public class ConnectionFactoryTest {
    static void main() {
        Producer dbz = Producer.builder().nome("NARUTO").build();

        ProducerRepository.save(dbz);
    }
}
