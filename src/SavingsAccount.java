public class SavingsAccount extends Account{
    private double interestRate;

    SavingsAccount(String owner, double startingBalance){
        // make an account first since our savings account is an account
        super(owner, startingBalance);

        // accounts don't have interest, but savings accounts do
        interestRate = .01;

        // set the type of account to "savings account"
        type = "savings account";
    }

    protected void earnInterest(){
        // calculate interest earned
        double interest = getBalance() * interestRate;

        // add interest to account
        adjustBalance(interest);
    }

    protected void setInterestRate(double interestRate){
        // interest rate should be between 0% and 100%
        if (interestRate > 0 && interestRate <1){
            this.interestRate = interestRate;
        } else {
            throw new IllegalArgumentException("That's not a valid interest rate.");
        }
    }
}
