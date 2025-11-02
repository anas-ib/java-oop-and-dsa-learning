public class Bank{
    private long account;
    private double bal;

    public long getAccount() {
        return account;
    }

    public void setAccount(long account) {
        this.account = account;
    }

    public double getBal() {
        return bal;
    }

    public void setBal(double bal) {
        this.bal = bal;
    }

    public void deposit(double amt){
        if(amt>0){
            bal+=amt;
            System.out.println("Deposited "+amt);
        }
        else {
            System.out.println("Invalid Deposit!!");
        }
    }

    public void withdraw(double amt){
        if(amt>0 && amt<=bal){
            bal-=amt;
            System.out.println("Withdraw of amount "+ amt +" is Successful");

        }
        else{
            System.out.println("Insufficient Funds!!");
        }
    }
}