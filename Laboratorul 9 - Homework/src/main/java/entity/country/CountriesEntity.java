package entity.country;

import entity.continent.ContinentRepository;
import entity.continent.ContinentsEntity;
import entity.file.AbstractEntity;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@NamedQueries({
        @NamedQuery(name = "CountriesFindById",
                query = "SELECT c FROM CountriesEntity c WHERE c.id = ?1"),

        @NamedQuery(name = "CountriesFindByName",
                query = "select e from CountriesEntity e where e.name = ?1")
})
@Table(name = "COUNTRIES", schema = "IP_DATABASE")
public class CountriesEntity extends AbstractEntity implements Serializable {

    @Id
    @Column(name = "ID")
    private int id;
    @Basic
    @Column(name = "NAME")
    private String name;

    @JoinColumn(name = "CODE", referencedColumnName = "ID")
    @ManyToOne
    private ContinentsEntity Continent;

    @Basic
    @Column(name = "CONTINENT")
    private String continent;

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

    public int getCode() {
        return Continent.getId();
    }

    public void setCode(int code) {
        ContinentRepository continentRepository = new ContinentRepository();
        this.Continent = continentRepository.findById(code);
    }

    public String getContinent() {
        return continent;
    }

    public void setContinent(String continent) {
        this.continent = continent;
    }

    @Override
    public String toString() {
        return "CountriesEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", code=" + Continent.getId() +
                ", continent='" + continent + '\'' +
                '}';
    }
}
