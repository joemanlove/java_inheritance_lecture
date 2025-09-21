// there will never be an account object created, there may be things that are accounts created

public abstract class Account {
    private int pin;
    private double balance;
    public final String owner;
    public String type;

    Account(String owner, double startingBalance){
        this.owner = owner;
        balance = startingBalance;
        setPin();
        type = "account";
    }

    // TODO write a real set pin method
    private void setPin(){
        pin = 1234;
    }

    @Override
    public String toString(){
        return owner + " has a balance of " + balance + " in their " + type + ".";
    }

    public double getBalance() {
        return balance;
    }

    protected void adjustBalance(double amount){
        // TODO add some handling for if the balance were made negative
        balance += amount;
    }

}
