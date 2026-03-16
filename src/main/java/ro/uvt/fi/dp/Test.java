package ro.uvt.fi.dp;

public class Test {
	public static void main(String[] args) {
		System.out.println("teste demo");

		Bank bcr = new Bank("BCR Bank");

		//REVAMEPED TO USE BUILDER aand some tests
		Client cl1 = new Client.Builder()
				.setName("Ionescu Ion")
				.setAddress("Timisoara")
				.addAccount(Account.TYPE.EUR, "EUR124", 200.9)
				.addAccount(Account.TYPE.RON, "RON1234", 400.0)
				.build();
		bcr.addClient(cl1);

		Client cl2 = new Client.Builder()
				.setName("Marinescu Marin")
				.setAddress("Timisoara")
				.addAccount(Account.TYPE.RON, "RON126", 100.0)
				.build();
		bcr.addClient(cl2);

		//TRYING TO TEST
		cl2.getAccount("RON126").depose(400);

		System.out.println(bcr);
		System.out.println("\n demo may have worked cheked the log file! ---");
	}
}