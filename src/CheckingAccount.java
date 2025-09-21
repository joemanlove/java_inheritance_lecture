public class CheckingAccount extends Account{
    private int lastCheckNumber;

    CheckingAccount(String owner, double startingBalance){
        super(owner, startingBalance);
        type = "checking account";
        // this was forgotten in the video causing checks to start at 0
        lastCheckNumber = 1000;
    }

    protected void orderChecks(){
        // deduct $50 from the account
        // TODO put this in a try catch for negative account issues
        adjustBalance(-50);

        // this is a standin for actually sending an order to the printer to print and mail checks
        System.out.println("Ordering checks...");

        // increase the last check number so there won't be two checks with the same number from this account
        lastCheckNumber += 100;
    }
}
