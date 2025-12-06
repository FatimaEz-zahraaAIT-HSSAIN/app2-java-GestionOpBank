import java.time.LocalDate;

public class Operation implements Comparable<Operation> {
    private LocalDate date;
    private double montant;
    private String type; // "VERS" ou "RETR"

    public Operation(LocalDate date, double montant, String type) {
        this.date = date;
        this.montant = montant;
        this.type = type;
    }

    public double getMontant() {
        return montant;
    }

    public String getType() {
        return type;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public int compareTo(Operation o) {
        return this.date.compareTo(o.date);
    }

    @Override
    public String toString() {
        return date + " | " + type + " | " + montant;
    }
}
