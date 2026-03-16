package ro.uvt.fi.dp;

public class Account implements Operations, Transfer {

	public static enum TYPE {
		EUR, RON
	};

	String accountCode = null;
	double amount = 0;
	Account.TYPE type = Account.TYPE.RON;

	protected Account(String accountCode, double amount, Account.TYPE type) {
		this.accountCode = accountCode;
		this.type = type;
		depose(amount);
	}

	//i wonder if the actual operations shouldnt be in a differnt class t
	@Override
	public double getTotalAmount() {
		Logger.getInstance().log("requested how much, total amount: " + this.amount);
		return amount + (amount * getInterest());
	}

	//really well name, shouldn't have deduced what this does
	@Override
	public void depose(double amount) {
		Logger.getInstance().log("Deposited " + amount + " of money into " + accountCode);
		this.amount += amount;
	}

	@Override
	public void retrieve(double amount) {
		Logger.getInstance().log("Amount subtracted: " + amount);
		this.amount -= amount;
	}

	@Override
	public String toString() {
		if (Account.TYPE.RON == this.type)
		{Logger.getInstance().log("Requested type of account" + this.type);
			return "Account RON: code=" + accountCode + ", amount=" + amount;}
		else
		{Logger.getInstance().log("Requested type of account" + this.type);
			return "Account EUR: code=" + accountCode + ", amount=" + amount;}
	}

	public String getAccountCode() {
		return accountCode;
	}

	public double getInterest() {
		if (Account.TYPE.RON == this.type) {
			if (amount < 500)
			{Logger.getInstance().log("Requested interest: " + amount);
				return 0.03;}
			else
			{Logger.getInstance().log("Requested interest: " + amount);
				return 0.08;}
		} else {
			return 0.01;
		}
	}

	//the transfer function
	@Override
	public void transfer(Account c, double s) {
		if (Account.TYPE.RON == this.type) {
			c.retrieve(s);
			depose(s);
		}
		Logger.getInstance().log("Requested transfer" + this.type);
	}

}
