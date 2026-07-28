package org.crud.repository;

import lombok.extern.log4j.Log4j2;
import org.crud.ConnectionFactory;
import org.crud.domain.Produtor;
import org.example.dominio.Producer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Log4j2
public class ProdutorRepository {

    public static void save(Produtor produtor) {
        String sql = "INSERT INTO anime_store.producer" + "(name)" + "VALUES('%s');".formatted(produtor.getNome());

        try (Connection connection = ConnectionFactory.getConnection(); Statement st = connection.createStatement()) {
            st.execute(sql);
        } catch (SQLException e) {
            log.info("Erro ao salvar o produtor {}", e.getMessage(), e);
        }

    }

    public static void delete(int id) {
        String sql = "DELETE FROM anime_store.producer WHERE id = %d".formatted(id);

        try (Connection connection = ConnectionFactory.getConnection();
             Statement stmt = connection.createStatement()) {
            int i = stmt.executeUpdate(sql);
            log.info("Deleted Producer {} Data base rows affected {}", id, i);
        } catch (SQLException sqlException) {
            log.error("Error while trying to delete producer {} ", id, sqlException);
        }
    }

    public static void update(Produtor produtor) {
        log.info("Updating producer {} Data base rows affected", produtor.getId());
        try (Connection connection = org.example.ConnectionFactory.getConnection();
             PreparedStatement ps = createUpdate(connection, produtor)) {
            ps.executeUpdate();
            log.info("Update producer {}", produtor);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static PreparedStatement createUpdate(Connection connection, Produtor producer) throws SQLException {
        String sql = "UPDATE anime_store.producer SET name = ? WHERE (id = ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, producer.getNome());
        preparedStatement.setInt(2, producer.getId());
        return preparedStatement;
    }

    public static List<Produtor> findByName(String nome) {
        log.info("Encontrando produtores pelo nome {} ", nome);
        List<Produtor> producers = new ArrayList<>();

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = createFindByName(connection, nome);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Produtor producer = Produtor
                        .builder()
                        .id(rs.getInt("id"))
                        .nome(rs.getString("name"))
                        .build();

                producers.add(producer);
            }

        } catch (SQLException sqlException) {
            log.error("Error while trying to find all producers {} ", sqlException.getMessage(), sqlException);
        }

        return producers;
    }


    private static PreparedStatement createFindByName(Connection connection, String nome) throws SQLException {
        String sql = "SELECT * FROM anime_store.producer where name like ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, String.format("%%%s%%", nome));
        return preparedStatement;
    }

    public static Optional<Produtor> findById(Integer id) {
        log.info("Encontrando produtores pelo id {} ", id);
        List<Produtor> producers = new ArrayList<>();

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = createFindById(connection, id);
             ResultSet rs = stmt.executeQuery()) {

            if (!rs.next()) Optional.empty();

            return Optional.of(Produtor
                    .builder()
                    .id(rs.getInt("id"))
                    .nome(rs.getString("name"))
                    .build());

        } catch (SQLException sqlException) {
            log.error("Error while trying to find producers by id {} ", sqlException.getMessage(), sqlException);
        }

        return Optional.empty();
    }


    private static PreparedStatement createFindById(Connection connection, Integer id) throws SQLException {
        String sql = "SELECT * FROM anime_store.producer where id like ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);
        return preparedStatement;
    }
}
