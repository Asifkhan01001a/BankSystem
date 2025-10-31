public interface BankInfo {
    void checkBalance(String passWord);
    void debit(String passWord,int amount) throws InterruptedException;
    void credit(String passWord,int amount) throws InterruptedException;
    void changePin(String oldPass,String newPass) throws InterruptedException;
    double rateOfInterest(int years);
}
