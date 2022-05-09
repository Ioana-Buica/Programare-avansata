package entity.file;

import javax.persistence.Basic;
import javax.persistence.Column;
import java.math.BigInteger;

public class AbstractEntity {

    private int id;
    private String name;

    private int code;
    private String continent;

    private String country;
    private Boolean capital;
    private Double latitude;
    private Double longitude;

}
