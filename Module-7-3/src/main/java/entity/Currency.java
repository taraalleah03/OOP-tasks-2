package entity;
import jakarta.persistence.*;

@Entity
@Table(name = "currency")

public class Currency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "abbreviation")
    private String shortName;

    private String name;

    @Column(name = "rate_to_usd")
    private double toUSD;

    // needed for JPA
    public Currency() {
    }

    public Currency(String name, String shortName, double toUSD){
        this.name = name;
        this.shortName = shortName;
        this.toUSD = toUSD;
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }

    public double getToUSD(){
        return toUSD;
    }
    public void setToUSD(double toUSD){
        this.toUSD = toUSD;
    }

    public String getName() {
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getShortName() {
        return shortName;
    }
    public void setShortName(String shortName){
        this.shortName = shortName;
    }
}
