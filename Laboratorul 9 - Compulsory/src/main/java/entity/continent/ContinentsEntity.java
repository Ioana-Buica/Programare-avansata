package entity.continent;

import entity.AbstractEntity;

import javax.persistence.*;
import java.math.BigInteger;

@Entity
@NamedQueries({
        @NamedQuery(name = "ContinentFindById",
                query = "SELECT c FROM ContinentsEntity c WHERE c.id = ?1"),

        @NamedQuery(name = "ContinentFindByName",
                query = "select e from ContinentsEntity e where e.name = ?1")
        })
@Table(name = "CONTINENTS", schema = "IP_DATABASE")
public class ContinentsEntity extends AbstractEntity {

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

    @Override
    public String toString() {
        return "ContinentsEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
