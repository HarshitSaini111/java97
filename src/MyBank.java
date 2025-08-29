import java.util.InputMismatchException;

public class MyBank {
    public static void main(String[] args) {
        Bank b =new Bank();// object
        try {
            b.withdrawal(12000);
        }
        catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
    }
}
