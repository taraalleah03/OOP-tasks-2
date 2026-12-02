package entity;
import jakarta.persistence.*;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private double amount;

    @ManyToOne
    private Currency source;

    @ManyToOne
    private Currency destination;

    public Transaction() { }

    public Transaction(double amount, Currency source, Currency destination) {
        this.amount = amount;
        this.source = source;
        this.destination = destination;
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }

    public double getAmount(){
        return amount;
    }
    public void setAmount(double amount){
        this.amount = amount;
    }

    public Currency getSource(){
        return source;
    }
    public void setSource(Currency source){
        this.source = source;
    }

    public Currency getDestination(){
        return destination;
    }
    public void setDestination(Currency destination){
        this.destination = destination;
    }
}
