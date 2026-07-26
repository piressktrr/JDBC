package org.example.repository;

import lombok.extern.log4j.Log4j2;
import org.example.ConnectionFactory;
import org.example.dominio.Producer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Log4j2 // so uma camada de abstração
public class ProducerRepository {
    public static void save(Producer producer) {
        String sql = "INSERT INTO anime_store.producer" + "(name)" + "VALUES('%s');".formatted(producer.getNome());

        try(Connection connection = ConnectionFactory.getConnection(); Statement stmt = connection.createStatement()){
             int i = stmt.executeUpdate(sql);
             log.info("Inserted Producer {} Data base rows affected {}", producer.getNome(),  i);
        } catch(SQLException sqlException){
            log.error("Error while trying to insert producer {} ", producer.getNome(), sqlException);
        }
    }

    public static void delete(int id) {
        String sql = "DELETE FROM anime_store.producer WHERE id = %d".formatted(id);

        try(Connection connection = ConnectionFactory.getConnection(); Statement stmt = connection.createStatement()){
            int i = stmt.executeUpdate(sql);
            log.info("Deleted Producer {} Data base rows affected {}", id,  i);
        } catch(SQLException sqlException){
            log.error("Error while trying to delete producer {} ", id, sqlException);
        }
    }


    public static void update(Producer producer) {
        String sql = "UPDATE anime_store.producer SET name='%s' WHERE id=%d".formatted(producer.getNome(), producer.getId());

        try(Connection connection = ConnectionFactory.getConnection(); Statement stmt = connection.createStatement()){
            int i = stmt.executeUpdate(sql);
            log.info("Updated Producer {} Data base rows affected {}", producer.getId(),  i);
        } catch(SQLException sqlException){
            log.error("Error while trying to update producer {} ", producer.getId(), sqlException);
        }
    }

    public static List<Producer> findAll() {
        log.info("Finding All Producers");
        return findByName("");
    }

    public static List<Producer> findByName(String nome) {
        String sql = "SELECT * FROM anime_store.producer where name like '%%%s%%'".formatted(nome);
        log.info("Finding producers by name");
        List<Producer> producers = new ArrayList<>();

        try(Connection connection = ConnectionFactory.getConnection();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql)){
            while(rs.next()) {
                Producer producer = Producer.builder()
                        .id(rs.getInt("id"))
                        .nome(rs.getString("name"))
                        .build();

                producers.add(producer);
            }

        } catch(SQLException sqlException){
            log.error("Error while trying to find all producers {} ", sqlException);
        }

        return producers;
    }


    public static void showProducerMetaData() {
        String sql = "SELECT * FROM anime_store.producer";
        log.info("Finding producer meta data");

        try(Connection connection = ConnectionFactory.getConnection();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql)){
            ResultSetMetaData metaData = rs.getMetaData();
            rs.next();
            int columnCount =  metaData.getColumnCount();
            log.info("Column Count: {}", columnCount);
            for (int i = 0; i < columnCount; i++) {
                log.info("Table name: {}", metaData.getColumnName(i + 1));
                log.info("Column Type: {}", metaData.getColumnTypeName(i + 1));
            }

        } catch(SQLException sqlException){
            log.error("Error while trying to show producer meta data {} ", sqlException);
        }


    }
}
