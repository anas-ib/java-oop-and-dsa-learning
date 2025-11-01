public class Test {
    public static void main(String[] args) {
        Bank b = new Bank();
        b.setAccount(123456789);
        b.deposit(2000);
        b.withdraw(500);
        System.out.println("avail balance: "+ b.getBal());
    }
}
