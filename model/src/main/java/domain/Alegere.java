package domain;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@jakarta.persistence.Entity
@Table(name="alegeri")
public class Alegere extends domain.Entity<Long> {

    @ManyToOne
    @JoinColumn(name="player_id")
    private Player player;
}
