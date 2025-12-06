import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

public class Compte {
    private int numero;
    private LocalDate dateCreation;
    private Client client;
    private ArrayList<Operation> operations;

    public Compte(int numero, LocalDate dateCreation, Client client) {
        this.numero = numero;
        this.dateCreation = dateCreation;
        this.client = client;
        this.operations = new ArrayList<>();
    }

    public void ajouterOperation(Operation op) {
        operations.add(op);
    }

    public double getSolde() {
        double solde = 0;
        for (Operation op : operations) {
            if (op.getType().equals("VERS")) solde += op.getMontant();
            else if (op.getType().equals("RETR")) solde -= op.getMontant();
        }
        return solde;
    }

    public void afficherDetails() {
        System.out.println("=== DÉTAIL DU COMPTE ===");
        System.out.println("Numéro : " + numero);
        System.out.println("Date création : " + dateCreation);
        System.out.println("Client : " + client);
        System.out.println("---- Opérations ----");
        Collections.sort(operations);
        for (Operation op : operations) {
            System.out.println(op);
        }
        System.out.println("---------------------");
        System.out.println("Solde final : " + getSolde());
    }
}
