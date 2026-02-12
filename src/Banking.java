class Bank {
    private String bankName = "State Bank of India"; // non-static member

    static class InterestCalculator {
        public static double calculateSimpleInterest(double principal, double rate, double time) {
            return (principal * rate * time) / 100;
        }

        public void showBankName() {
            System.out.println("Static nested class cannot access non-static members directly.");
        }

        public void showBankName(Bank b) {
            System.out.println("Bank Name: " + b.bankName);
        }
    }
}

public class Banking {
    public static void main(String[] args) {
        double si = Bank.InterestCalculator.calculateSimpleInterest(10000, 5, 2);
        System.out.println("Simple Interest: " + si);

        Bank.InterestCalculator calc = new Bank.InterestCalculator();
        calc.showBankName();

        Bank bank = new Bank();
        calc.showBankName(bank);
    }
}
