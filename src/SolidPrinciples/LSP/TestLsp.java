package SolidPrinciples.LSP;

public class TestLsp {
    static void main() {
        FixedTermAccount fta = new FixedTermAccount();
        fta.deposit(1000);
        System.out.println("Current Balance"+fta.getBalance());
        SavingsAccount sa = new SavingsAccount();
        sa.deposit(2000);
        sa.withdraw(200);
        System.out.println("Current Balance"+sa.getBalance());


    }
}
