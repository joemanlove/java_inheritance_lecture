public class Main {
    public static void main(String[] args) {
        System.out.println("Inheritance!");

        // testing out a savings account
        SavingsAccount testSavingsAccount = new SavingsAccount("Joe", 123.23, .01);
        System.out.println(testSavingsAccount);
        testSavingsAccount.applyInterest();
        System.out.println(testSavingsAccount);

        // testing out a checking account
        CheckingAccount testCheckingAccount = new CheckingAccount("Bill", 54.36);
        System.out.println(testCheckingAccount);
        testCheckingAccount.orderChecks();
        System.out.println(testCheckingAccount);

        // testing out a HY savings account
        HighYieldSavingsAccount testHYSavingsAccount = new HighYieldSavingsAccount("Xavier", 265.14);
        System.out.println(testHYSavingsAccount);
        testHYSavingsAccount.applyInterest();
        System.out.println(testHYSavingsAccount);

    }
}
