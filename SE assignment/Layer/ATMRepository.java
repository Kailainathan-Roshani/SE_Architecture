public class ATMRepository {

    int balance = 10000;

    public int getBalance(){
        return balance;
    }

    public void updateBalance(int amount){
        balance -= amount;
        System.out.println("Balance : " + balance);
    }
}