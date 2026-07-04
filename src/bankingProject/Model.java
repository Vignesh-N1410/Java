package bankingProject;

public class Model {
	 private int accountNo;
	    private String name;
	    private double balance;

	    public Model(int accountNo, String name, double balance) {
	        this.accountNo = accountNo;
	        this.name = name;
	        this.balance = balance;
	    }

	    public int getAccountNo() {
	        return accountNo;
	    }

	    public String getName() {
	        return name;
	    }

	    public double getBalance() {
	        return balance;
	    }

}
