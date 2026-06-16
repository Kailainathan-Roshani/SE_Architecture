// CONTROLLER → connects Model & View
public class ATMController {
    private BankAccount model;
    private ATMView view;

    public ATMController(BankAccount model, ATMView view) {
        this.model = model;
        this.view = view;
    }

    public void processWithdrawal() {

        int amount = view.getAmount();

        if (model.withdraw(amount)) {
            view.showMessage("Withdraw Successful!");
            view.showMessage("Remaining Balance: " + model.getBalance());
        } else {
            view.showMessage("Insufficient Balance!");
        }
    }
}