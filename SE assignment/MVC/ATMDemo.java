public class ATMDemo {
    public static void main(String[] args) {

        // Model
        BankAccount account = new BankAccount();

        // View
        ATMView view = new ATMView();

        // Controller
        ATMController controller = new ATMController(account, view);

        // Start ATM process
        controller.processWithdrawal();
    }
}