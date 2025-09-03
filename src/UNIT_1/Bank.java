package UNIT_1;

public class Bank {
    private int balance=10000;
    public void withdrawal(int amount){
        if(amount>balance){
            throw new InsufficientBalanceException("cannot withdraw amount greater than balance");
        }
        else{
            balance= balance-amount;
            System.out.println("withdrawl successful,remaining balance"+balance);
        }
    }
}
