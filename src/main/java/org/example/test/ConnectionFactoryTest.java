package org.example.test;

import lombok.extern.log4j.Log4j2;
import org.example.dominio.Producer;
import org.example.repository.ProducerRepository;
import org.example.service.ProducerService;

import java.util.List;

@Log4j2
public class ConnectionFactoryTest {
    static void main() {
        Producer dbz = Producer.builder().nome("TOKYO GHOUl").build();
        Producer alucard = Producer.builder().id(5).nome("ALUCARD").build();

//        ProducerRepository.save(dbz);
//        ProducerRepository.delete(13);
//        ProducerRepository.update(alucard);
//        List<Producer> producers = ProducerRepository.findAll();
//        List<Producer> tokyoGhoul = ProducerRepository.findByName("TOKYO GHOUL");
//        log.info("producers: " + tokyoGhoul);


        ProducerService.showProducerMetaData();
    }
}
