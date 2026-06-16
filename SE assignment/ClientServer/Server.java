public class Server {

    int balance = 10000;

    public void withdraw(int amount){

        if(balance >= amount){

            balance -= amount;

            System.out.println("Cash Withdrawn");
            System.out.println("Balance : " + balance);

        }else{

            System.out.println("Insufficient Balance");

        }

    }

}