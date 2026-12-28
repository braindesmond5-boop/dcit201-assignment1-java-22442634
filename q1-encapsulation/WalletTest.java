// Name: Desmond Akordor Brain Acquah | ID: 22442634 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Withdraw 100 with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100, "1234"));
        System.out.println("Kofi withdraws 2000 (more than balance): " + kofi.withdraw(2000, "4321"));
        // Ama has used 1500 of the 5000 limit, so 4000 is too much
        System.out.println("Withdraw 4000 (over daily limit): " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN to 12a4: " + ama.changePin("1234", "12a4"));
        System.out.println("Change PIN to 5678: " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw 100 with old PIN: " + ama.withdraw(100, "1234"));
        System.out.println("Withdraw 100 with new PIN: " + ama.withdraw(100, "5678"));

        try {
            new MoMoWallet("Yaw", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone: " + e.getMessage());
        }
        try {
            new MoMoWallet("Yaw", "0201112222", "11");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
    }
}
