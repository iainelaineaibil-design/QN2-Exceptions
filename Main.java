public class Main {

    public static void main(String[] args) {

        // Part (a)
        System.out.println("PART A");
        System.out.println(Mystery.mystery());

        System.out.println();

        // Part (b)
        System.out.println("PART B");

        System.out.println("risky(0) returns: "
                + Risky.risky(0));

        System.out.println();

        System.out.println("risky(2) returns: "
                + Risky.risky(2));

        System.out.println();

        // Part (c)
        System.out.println("PART C");

        Account account = new Account();

        try {

            account.withdraw(700);

        } catch (InsufficientFundsException e) {

            System.out.println(e.getMessage());
        }

        System.out.println();

        // Part (d)
        System.out.println("PART D");

        ReadFile.readData();
    }
}