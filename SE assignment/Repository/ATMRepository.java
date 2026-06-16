public class ATMRepository {

    int balance = 10000;

    public int getBalance(){
        return balance;
    }

    public void saveBalance(int amount){
        balance -= amount;
    }

}