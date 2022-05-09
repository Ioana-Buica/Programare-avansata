package entity.city;

import entity.country.CountriesEntity;
import entity.country.CountriesRepository;
import entity.file.AbstractEntity;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@NamedQueries({
        @NamedQuery(name = "CityFindByPopulation",
                query = "SELECT c FROM CitiesEntity c WHERE c.population = ?1"),

        @NamedQuery(name = "CityFindById",
                query = "SELECT c FROM CitiesEntity c WHERE c.id = ?1"),

        @NamedQuery(name = "CityFindByName",
                query = "select e from CitiesEntity e where e.name = ?1")
})
@Table(name = "CITIES", schema = "IP_DATABASE")
public class CitiesEntity extends AbstractEntity implements Serializable {

    @Id
    @Column(name = "ID")
    private int id;

    @Basic
    @Column(name = "COUNTRY")
    private String country;

    @Basic
    @Column(name = "NAME")
    private String name;
    @Basic
    @Column(name = "CAPITAL")
    private int capital;
    @Basic
    @Column(name = "LATITUDE")
    private float latitude;
    @Basic
    @Column(name = "LONGITUDE")
    private float longitude;
    @Basic
    @Column(name = "POPULATION")
    private int population;

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCountry() {
        return this.country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapital() {
        return capital;
    }

    public void setCapital(int capital) {
        this.capital = capital;
    }

    public float getLatitude() {
        return latitude;
    }

    public void setLatitude(float latitude) {
        this.latitude = latitude;
    }

    public float getLongitude() {
        return longitude;
    }

    public void setLongitude(float longitude) {
        this.longitude = longitude;
    }

    @Override
    public String toString() {
        return "CitiesEntity{" +
                "id=" + id +
                ", country='" + country + '\'' +
                ", name='" + name + '\'' +
                ", capital=" + capital +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", population=" + population +
                '}';
    }
}
