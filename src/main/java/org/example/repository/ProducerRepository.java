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

        try (Connection connection = ConnectionFactory.getConnection(); Statement stmt = connection.createStatement()) {
            int i = stmt.executeUpdate(sql);
            log.info("Inserted Producer {} Data base rows affected {}", producer.getNome(), i);
        } catch (SQLException sqlException) {
            log.error("Error while trying to insert producer {} ", producer.getNome(), sqlException);
        }
    }

    public static void delete(int id) {
        String sql = "DELETE FROM anime_store.producer WHERE id = %d".formatted(id);

        try (Connection connection = ConnectionFactory.getConnection(); Statement stmt = connection.createStatement()) {
            int i = stmt.executeUpdate(sql);
            log.info("Deleted Producer {} Data base rows affected {}", id, i);
        } catch (SQLException sqlException) {
            log.error("Error while trying to delete producer {} ", id, sqlException);
        }
    }

    private static void saveTransaction(List<Producer> producer) throws SQLException {
        try (Connection connection = ConnectionFactory.getConnection()) {
            connection.setAutoCommit(false);
            PreparedStatementSaveTransaction(connection, producer);
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static void PreparedStatementSaveTransaction(Connection connection, List<Producer> producer) throws SQLException {
        String sql = "INSERT INTO anime_store.producer" + "(name)" + "VALUES(?);";
        boolean shouldRollback = false;

        for (Producer producer1 : producer) {
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                log.info("Saving object {}", producer1.getNome());
                preparedStatement.setString(1, producer1.getNome());
                preparedStatement.execute();
            } catch (SQLException sqlException) {
                sqlException.printStackTrace();
                shouldRollback = true; //rollback é justamente pra voltar tdo e reniciar a transaçao (caso algo n for concluido)
            }
        }

        if (shouldRollback) {
            log.warn("Rolling back transaction");
            connection.rollback();
        }
    }

    public static void update(Producer producer) {
        String sql = "UPDATE anime_store.producer SET name='%s' WHERE id=%d".formatted(producer.getNome(), producer.getId());

        try (Connection connection = ConnectionFactory.getConnection(); Statement stmt = connection.createStatement()) {
            int i = stmt.executeUpdate(sql);
            log.info("Updated Producer {} Data base rows affected {}", producer.getId(), i);
        } catch (SQLException sqlException) {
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

        try (Connection connection = ConnectionFactory.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Producer producer = Producer.builder()
                        .id(rs.getInt("id"))
                        .nome(rs.getString("name"))
                        .build();

                producers.add(producer);
            }

        } catch (SQLException sqlException) {
            log.error("Error while trying to find all producers {} ", sqlException);
        }

        return producers;
    }


    public static void showProducerMetaData() {
        String sql = "SELECT * FROM anime_store.producer";
        log.info("Finding producer meta data");

        try (Connection connection = ConnectionFactory.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            ResultSetMetaData metaData = rs.getMetaData();
            rs.next();
            int columnCount = metaData.getColumnCount();
            log.info("Column Count: {}", columnCount);
            for (int i = 0; i < columnCount; i++) {
                log.info("Table name: {}", metaData.getColumnName(i + 1));
                log.info("Column Type: {}", metaData.getColumnTypeName(i + 1));
            }

        } catch (SQLException sqlException) {
            log.error("Error while trying to show producer meta data {} ", sqlException);
        }


    }

    public static void showDriverMetaData() {
        log.info("Finding producer meta data");

        try (Connection connection = ConnectionFactory.getConnection()) {
            DatabaseMetaData dbMetaData = connection.getMetaData();
            if (dbMetaData.supportsResultSetType(ResultSet.TYPE_FORWARD_ONLY)) {
                log.info("ResultSetType: {}", ResultSet.TYPE_FORWARD_ONLY);
                if (dbMetaData.supportsResultSetConcurrency(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY)) {
                    log.info("ResultSetConcurrency: {}", ResultSet.CONCUR_READ_ONLY);
                }
            }

            if (dbMetaData.supportsResultSetType(ResultSet.TYPE_SCROLL_INSENSITIVE)) {
                log.info("ResultSetType: {}", ResultSet.TYPE_SCROLL_INSENSITIVE); // COLOCA NA MEMORIA
                //  NAO ATUALIZA EM TEMPO REAL
                if (dbMetaData.supportsResultSetConcurrency(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY)) {
                    log.info("ResultSetConcurrency: {}", ResultSet.TYPE_SCROLL_INSENSITIVE);
                }
            }
            if (dbMetaData.supportsResultSetType(ResultSet.TYPE_SCROLL_SENSITIVE)) {
                log.info("ResultSetType: {}", ResultSet.TYPE_SCROLL_SENSITIVE);
                // permite ver alterações do bnaco de dados em tempo real, o insensitive nao permite
                // fica em estado constante de vigilancia
                if (dbMetaData.supportsResultSetConcurrency(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY)) {
                    log.info("ResultSetConcurrency: {}", ResultSet.TYPE_SCROLL_SENSITIVE);
                }
            }

        } catch (SQLException sqlException) {
            log.error("Error while trying to show producer meta data {} ", sqlException);
        }


    }

    public static void showTypeScrollWorking() {
        String sql = "SELECT * FROM anime_store.producer";
        try (Connection connection = ConnectionFactory.getConnection();
             Statement statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
             ResultSet rs = statement.executeQuery(sql)) {
//                log.info("First row? {}", rs.first());
//                log.info(rs.getRow());
//                log.info(Producer.builder().id(rs.getInt("id")).nome(rs.getString("name")).build());
//
//                log.info("Last row? {}", rs.last());
//                log.info(rs.getRow());
//                log.info(Producer.builder().id(rs.getInt("id")).nome(rs.getString("name")).build());
//
//                log.info("Next row? {}", rs.next());
//                log.info(rs.getRow());
//                log.info(Producer.builder().id(rs.getInt("id")).nome(rs.getString("name")).build());
//
//                log.info("RELATIVE row? {} ", rs.relative(-1)) ; // volta uma linha
//                log.info(rs.getRow());
//                log.info(Producer.builder().id(rs.getInt("id")).nome(rs.getString("name")).build());
//
//                log.info("Absolute row? {} ", rs.absolute(2)) ;
//                log.info(rs.getRow());
//                log.info(Producer.builder().id(rs.getInt("id")).nome(rs.getString("name")).build());
//
//                log.info("Is last? {} ", rs.isLast());
            rs.last();
            rs.isAfterLast();
            while (rs.previous()) {
                log.info(Producer.builder().id(rs.getInt("id")).nome(rs.getString("name")).build());

            }

        } catch (SQLException sqlException) {
            log.info("Error while trying to show producer meta data {} ", sqlException);
        }
    }

    public static List<Producer> findByNameAndUpdateToUpperCase(String nome) {
        String sql = "SELECT * FROM anime_store.producer where name like '%%%s%%'".formatted(nome);
        log.info("Finding producers by name");
        List<Producer> producers = new ArrayList<>();

        try (Connection connection = ConnectionFactory.getConnection();
             Statement stmt = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                rs.updateString("name", rs.getString("name").toUpperCase());
                rs.updateRow();
                Producer producer = Producer.builder()
                        .id(rs.getInt("id"))
                        .nome(rs.getString("name"))
                        .build();

                producers.add(producer);
            }

        } catch (SQLException sqlException) {
            log.error("Error while trying to find all producers {} ", sqlException);
        }

        return producers;
    }

    public static List<Producer> findByNamePreparedStatement(String nome) {
//        String sql = "SELECT * FROM anime_store.producer where name like ?";
        log.info("Finding producers by name");
        List<Producer> producers = new ArrayList<>();

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = createPreparedStatement(connection, nome);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Producer producer = Producer.builder()
                        .id(rs.getInt("id"))
                        .nome(rs.getString("name"))
                        .build();

                producers.add(producer);
            }

        } catch (SQLException sqlException) {
            log.error("Error while trying to find all producers {} ", sqlException);
        }

        return producers;
    }

    public static void updatePreparedStatement(Producer producer) {
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement ps = updatePreparedStatement(connection, producer)) {
            int rowsAffected = ps.executeUpdate();
            log.info("Update producer {} rows affected {}", producer, rowsAffected);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static PreparedStatement createPreparedStatement(Connection connection, String nome) throws SQLException {
        String sql = "UPDATE anime_store.producer SET name = ? WHERE id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, nome); // substitui o ? e sempre começa de 1
        return preparedStatement;
    }

    private static PreparedStatement updatePreparedStatement(Connection connection, Producer producer) throws SQLException {
        String sql = "UPDATE anime_store.producer SET name = ? WHERE (id = ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, producer.getNome()); // substitui o ? e sempre começa de 1
        preparedStatement.setInt(2, producer.getId()); // substitui o ? e sempre começa de 1
        return preparedStatement;
    }
}
