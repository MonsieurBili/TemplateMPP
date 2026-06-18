package domain;

import jakarta.persistence.Column;
import jakarta.persistence.Table;

@jakarta.persistence.Entity
@Table(name="players")
public class Player extends domain.Entity<Long> {

    @Column(name="name")
    private String name;

    public Player(String name) {
        this.name = name;
    }
    public Player() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return this.getName() +" - jucator";
    }

}
