package ro.uvt.fi.dp;

import java.util.Arrays;

public class Client {
	public static final int MAX_ACCOUNTS_NO = 5;

	private String name;
	private String address;
	private Account accounts[];
	private int accountsNo = 0;

	// we force using builder
	private Client() {
		this.accounts = new Account[MAX_ACCOUNTS_NO];
	}

	// implementing said builder
	public static class Builder {
		private final Client client = new Client();

		public Builder setName(String name) {
			client.name = name;
			return this;
		}

		public Builder setAddress(String address) {
			client.address = address;
			return this;
		}

		public Builder addAccount(Account.TYPE type, String accountCode, double amount) {
			if (client.accountsNo < MAX_ACCOUNTS_NO) {
				client.accounts[client.accountsNo++] = factoryaccounts.createAccount(type, accountCode, amount);
			}
			return this;
		}

		public Client build() {
			if (client.name == null) throw new IllegalStateException("We need the client name ");
			return client;
		}
	}

	public Account getAccount(String accountCode) {
		for (int i = 0; i < accountsNo; i++) {
			if (accounts[i].getAccountCode().equals(accountCode)) {
				return accounts[i];
			}
		}
		return null;
	}

	@Override
	public String toString() {
		return "\n\tClient [name=" + name + ", address=" + address + ", accounts=" + Arrays.toString(accounts) + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}