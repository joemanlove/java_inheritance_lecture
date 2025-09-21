// the abstract modifier means we can't actually make an Account, we can only use this to create specific kinds of accounts

public abstract class Account {
    private int pin;
    private double balance;
    public final String owner;
    public String type;

    Account(String owner, double startingBalance){
        this.owner = owner;
        balance = startingBalance;
        pin = 1234;
        type = "account";
    }

    // you don't actually need the Override keyword, but it will save you headaches later
    // if you're intending to override a method you should definitely use the keyword Override
    @Override
    public String toString(){
        return owner + " has a balance of " + balance + " in their " + type + ".";
    }

    // TODO write a setPin method

    // TODO write an adjustBalance method

    protected double getBalance(){
        return balance;
    }

    /**
     * Set a new balance for an account
     *
     * @param newBalance the new balance of the account
     * @throws ArithmeticException if the new balance is negative
     */
    protected void setBalance(double newBalance){
        if (newBalance >= 0) {
            balance = newBalance;
        } else {
            throw new ArithmeticException("Account balance cannot be negative.");
        }
    }

}
