package org.example.test;

import lombok.extern.log4j.Log4j2;
import org.example.dominio.Producer;
import org.example.repository.ProducerRepositoryRowSet;
import org.example.service.ProducerServiceRowSet;

import java.util.List;
@Log4j2
public class ConnectionFactoryTest02 {
    static void main() {
        Producer producerToUpd = Producer.builder().id(1).nome("naruto").build();
        ProducerServiceRowSet.updateRSet(producerToUpd);
        System.out.println("--------");
         List<Producer> naruto = ProducerServiceRowSet.findByNameJdbcRowSet("   ");
         log.info(naruto);
    }
}