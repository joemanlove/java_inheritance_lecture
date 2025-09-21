public class HighYieldSavingsAccount extends SavingsAccount{
    HighYieldSavingsAccount(String owner, double startingBalance){
        // a high yield savings account is just a savings account with 3.9% interest.
        super(owner, startingBalance);
        setInterestRate(.039);
    }

    // TODO add methods that a HY account should have
}
