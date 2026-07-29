package org.crud.repository;

import lombok.extern.log4j.Log4j2;
import org.crud.ConnectionFactory;
import org.crud.domain.Anime;
import org.crud.domain.Produtor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Log4j2
public class AnimeRepository {

    public static void save(Anime Anime) {

        try (Connection connection = ConnectionFactory.getConnection(); PreparedStatement st = createSave(connection, Anime)) {
            st.execute();
            log.info("Anime save success. {} {} {}", Anime.getNome(), Anime.getEpisodes(),
                    Anime.getProdutor().getNome());
        } catch (SQLException e) {
            log.info("Erro ao salvar o Anime {}", e.getMessage(), e);
        }

    }


    private static PreparedStatement createSave(Connection connection, Anime anime) throws SQLException {
        String sql = "INSERT INTO anime_store.anime (name, episodes, producer_id) VALUES(?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, anime.getNome());
        ps.setInt(2, anime.getEpisodes());
        ps.setInt(3, anime.getProdutor().getId());
        return ps;
    }

    public static void delete(int id) {
        String sql = "DELETE FROM anime_store.anime WHERE id = %d".formatted(id);

        try (Connection connection = ConnectionFactory.getConnection();
             Statement stmt = connection.createStatement()) {
            int i = stmt.executeUpdate(sql);
            log.info("Deleted anime {} Data base rows affected {}", id, i);
        } catch (SQLException sqlException) {
            log.error("Error while trying to delete anime {} ", id, sqlException);
        }
    }

    public static void update(Anime Anime) {
        log.info("Updating anime {} Data base rows affected", Anime.getId());
        try (Connection connection = org.example.ConnectionFactory.getConnection();
             PreparedStatement ps = createUpdate(connection, Anime)) {
            ps.executeUpdate();
            log.info("Update anime {}", Anime);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static PreparedStatement createUpdate(Connection connection, Anime anime) throws SQLException {
        String sql = "UPDATE anime_store.anime SET name = ?, episodes = ? WHERE (id = ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, anime.getNome());
        preparedStatement.setInt(2, anime.getEpisodes());
        preparedStatement.setInt(3, anime.getId());
        return preparedStatement;
    }

    public static List<Anime> findByName(String nome) {
        log.info("Encontrando Animees pelo nome {} ", nome);
        List<Anime> animes = new ArrayList<>();

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = createFindByName(connection, nome);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Produtor p = Produtor.builder()
                        .nome(rs.getString("producer_name"))
                        .id(rs.getInt("producer_id"))
                        .build();

                Anime anime = Anime
                        .builder()
                        .id(rs.getInt("id"))
                        .nome(rs.getString("name"))
                        .episodes(rs.getInt("episodes"))
                        .produtor(p)
                        .build();

                animes.add(anime);
            }

        } catch (SQLException sqlException) {
            log.error("Error while trying to find all animes {} ", sqlException.getMessage(), sqlException);
        }

        return animes;
    }


    private static PreparedStatement createFindByName(Connection connection, String nome) throws SQLException {
        String sql = "SELECT a.id, a.name, a.episodes, a.producer_id, p.name as 'producer_name' FROM anime_store.anime a " +
                "inner join anime_store.producer p on a.producer_id  = p.id  where a.name like ?";

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, String.format("%%%s%%", nome));
        return preparedStatement;
    }

    public static Optional<Anime> findById(Integer id) {
        log.info("Encontrando Animes pelo id {} ", id);


        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = createFindById(connection, id);
             ResultSet rs = stmt.executeQuery()) {

            if (!rs.next()) Optional.empty();

            Anime anime = Anime
                    .builder()
                    .id(rs.getInt("id"))
                    .nome(rs.getString("name"))
                    .episodes(rs.getInt("episodes"))
                    .produtor(Produtor.builder()
                            .nome(rs.getString("produtor_name"))
                            .id(rs.getInt("produtor_id"))
                            .build())
                    .build();

            return Optional.of(anime);

        } catch (SQLException sqlException) {
            log.error("Error while trying to find animes by id {} ", sqlException.getMessage(), sqlException);
        }

        return Optional.empty();
    }


    private static PreparedStatement createFindById(Connection connection, Integer id) throws SQLException {
        String sql = "SELECT a.id, a.name, a.episodes, a.producer_id, p.name as 'producer_name' FROM anime_store.anime a " +
                "inner join anime_store.producer p on a.producer_id  = p.id  where a.id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);
        return preparedStatement;
    }
}
