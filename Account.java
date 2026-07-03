public class Account {

    private double balance = 500;

    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount > balance) {

            throw new InsufficientFundsException(
                    "Insufficient balance.");
        }

        balance -= amount;

        System.out.println("Withdrawal Successful");
        System.out.println("Remaining Balance: " + balance);
    }
}