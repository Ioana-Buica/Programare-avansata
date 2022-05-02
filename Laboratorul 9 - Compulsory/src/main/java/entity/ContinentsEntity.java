package entity;

import javax.persistence.*;
import java.math.BigInteger;

@Entity
@Table(name = "CONTINENTS", schema = "IP_DATABASE")
public class ContinentsEntity {

    @Id
    @Column(name = "ID")
    private int id;
    @Basic
    @Column(name = "NAME")
    private String name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
