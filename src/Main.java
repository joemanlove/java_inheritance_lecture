public class Main {
    public static void main(String[] args) {
        System.out.println("Inheritance!");

        // Account testAccount = new Account("Joe", 123.45);
        // System.out.println(testAccount);

        SavingsAccount testSavingsAccount = new SavingsAccount("Joe", 123.45);
        System.out.println(testSavingsAccount);
        testSavingsAccount.earnInterest();
        System.out.println(testSavingsAccount);

        CheckingAccount testCheckingAccount = new CheckingAccount("Bill", 345.67);
        System.out.println(testCheckingAccount);
        testCheckingAccount.orderChecks();
        System.out.println(testCheckingAccount);

        HighYieldSavingsAccount testHYSavingsAccount = new HighYieldSavingsAccount("Xavier", 234.56);
        System.out.println(testHYSavingsAccount);
        testHYSavingsAccount.earnInterest();
        System.out.println(testHYSavingsAccount);

    }
}
