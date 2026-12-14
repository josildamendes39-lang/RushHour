
package hu.nye.rushhour.persistence;

import java.util.List;

public interface PlayerRepository {

    void save(PlayerRecord playerRecord);

    PlayerRecord findByName(String playerName);

    List<PlayerRecord> findAll();
}
