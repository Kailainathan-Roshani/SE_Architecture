public class ATMService {

    ATMRepository repo = new ATMRepository();

    public void withdraw(int amount) {

        if (repo.getBalance() >= amount) {
            repo.saveBalance(amount);
            System.out.println("Success");
            System.out.println("Balance : " + repo.getBalance());
        } else {
            System.out.println("Insufficient Balance");
        }

    }

}