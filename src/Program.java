import java.time.LocalDate;

public class Program {
    public static void main(String[] args) {
        Client client = new Client("AB12345", "Hassan", "Amine", "0612345678");
        Compte compte = new Compte(5001, LocalDate.now(), client);

        compte.ajouterOperation(new Operation(LocalDate.of(2024, 11, 1), 3000, "VERS"));
        compte.ajouterOperation(new Operation(LocalDate.of(2024, 11, 5), 500, "RETR"));
        compte.ajouterOperation(new Operation(LocalDate.of(2024, 10, 28), 1500, "VERS"));

        compte.afficherDetails();
    }
}
