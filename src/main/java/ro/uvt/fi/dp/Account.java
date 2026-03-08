package ro.uvt.fi.dp;

public class Account implements Operations, Transfer {

	public static enum TYPE {
		EUR, RON
	};

	String accountCode = null; //IBAN
	double amount = 0;
	Account.TYPE type = Account.TYPE.RON;

	protected Account(String accountCode, double amount, Account.TYPE type) {
		this.accountCode = accountCode;
		this.type = type;
		depose(amount);
	}

	@Override
	public double getTotalAmount() {
		Logger.getInstance().log("Requested total amount: " + getTotalAmount());
		return amount + amount * getInterest();

	}

	@Override
	public void depose(double amount) {
		Logger.getInstance().log("Deposited " + amount + " into " + accountCode);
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
		{Logger.getInstance().log("Requested account type" + this.type);
			return "Account RON: code=" + accountCode + ", amount=" + amount;}
		else
		{Logger.getInstance().log("Requested account type" + this.type);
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

	@Override
	public void transfer(Account c, double s) {
		if (Account.TYPE.RON == this.type) {
			c.retrieve(s);
			depose(s);
		}
		Logger.getInstance().log("Requested transfer" + this.type);
	}

}
