public class AccountTest {
    public static void main(String[] args) {
        
        SavingsAccount sa01 = new SavingsAccount();
        sa01.balance = 5000;
        sa01.name = "Rafa";
        sa01.interestRate = 20;
        sa01.deposit(100);

        SavingsAccount sa0002 = new SavingsAccount();
        sa0002.balance = 3000;
        sa0002.balance += sa0002.calcInterest();
        sa0002.name = "Rain";
        sa0002.interestRate = 12;

        sa01.displayCustomer();
        sa0002.displayCustomer();

        Bond Bnd = new Bond();
        Bnd.setTermAndRate(72);
        Bnd.earnInterest();
        
    }
}