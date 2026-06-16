public class ATMService {

    ATMRepository repo = new ATMRepository();

    public void withdraw(int amount) {

        if(repo.getBalance() >= amount){
            repo.updateBalance(amount);
            System.out.println("Cash Withdrawn");
        }else{
            System.out.println("Insufficient Balance");
        }
    }
}