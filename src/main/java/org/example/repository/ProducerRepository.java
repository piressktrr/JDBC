package org.example.repository;

import lombok.extern.log4j.Log4j2;
import org.example.ConnectionFactory;
import org.example.dominio.Producer;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

@Log4j2 // so uma camada de abstração
public class ProducerRepository {
    public static void save(Producer producer) {
        String sql = "INSERT INTO anime_store.producer" + "(name)" + "VALUES('%s');".formatted(producer.getNome());

        try(Connection connection = ConnectionFactory.getConnection(); Statement stmt = connection.createStatement()){
             int i = stmt.executeUpdate(sql);
             log.info("Data base rows affected {}",   i);
        } catch(SQLException sqlException){
            System.out.println(sqlException.getMessage());
        }
    }
}
