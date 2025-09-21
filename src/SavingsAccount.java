public class SavingsAccount extends Account{
    private double interestRate;

    SavingsAccount(String owner, double startingBalance, double interestRate){
        // make an account first since our savings account is an account
        super(owner, startingBalance);
        // accounts don't have interest, but savings accounts do
        this.interestRate = interestRate;
        // set the type of account to "savings account"
        type = "savings account";
    }

    public void applyInterest(){
        // get the balance before interest
        double oldBalance = getBalance();
        // calculate the new balance
        double newBalance = (1+interestRate)*oldBalance;
        // set the balance to the new balance
        setBalance(newBalance);
    }
}
