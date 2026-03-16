package ro.uvt.fi.dp;

public class factoryaccounts {

    public static Account createAccount(Account.TYPE type, String code, double initialAmount) {
        return new Account(code, initialAmount, type);
    }
}