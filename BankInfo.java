public interface BankInfo {
    void checkBalance(String passWord);
    void debit(String passWord,int amount);
    void credit(String passWord,int amount);
    void changePin(String oldPass,String newPass);
    void rateOfInterest(int year);


}
