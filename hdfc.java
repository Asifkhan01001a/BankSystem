import java.util.UUID;

public class hdfc implements BankInfo{
    private String acNo;
    private String passWord;
    private int balance;
    private String name;
    private final double ROI;


    hdfc(String passWord,int balance,String name){
        this.passWord=passWord;
        this.balance=balance;
        this.name=name;
        this.ROI=7.8;
        acNo= String.valueOf(UUID.randomUUID());
    }


    public String getAcNo() {
        return acNo;
    }

    public String getName() {
        return name;
    }

    public double getROI() {
        return ROI;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void checkBalance(String passWord) {
        if(!this.passWord.equals(passWord)){
            System.out.println("Enter valid password");
        }
        if(this.passWord.equals(passWord)){
           System.out.println(balance);
        }

    }

    @Override
    public void debit(String passWord, int amount) {
        if(!this.passWord.equals(passWord)){
            System.out.println("Enter valid password");
        }
        if(this.passWord.equals(passWord) && balance<amount){
            System.out.println("Pahele kama le bhai");
        }

        if(this.passWord.equals(passWord) && amount<balance){
            System.out.println("wait for a few sec");
            balance-=amount;
//            wait(5);
            System.out.println("collect your cash");
//            wait(5);
            System.out.println(balance);
//            wait(5);
            System.out.println("thank for visiting HDFC bank");
        }
    }

    @Override
    public void credit(String passWord, int amount){
        if(!this.passWord.equals(passWord) ){
            System.out.println("Enter valid password");
        }
        int temp=balance;
        if(this.passWord.equals(passWord)){
            balance+=amount;

            System.out.println("the amount credited succesfull "  + "last balance : " + temp  + " current balance : " + balance );
            System.out.println("**********thank for visiting HDFC bank**************");
        }


    }

    @Override
    public void changePin(String oldPass, String newPass) throws InterruptedException {
//        System.out.println("Enter old pass");
        wait(5);
        if(!this.passWord.equals(oldPass)){
            System.out.println("Enter valid pass");
        }

        this.passWord=newPass;
        System.out.println("Password changed succesfully");
        System.out.println("thank for visiting HDFC bank");
    }

    @Override
    public double rateOfInterest(int years) {
        return (this.balance*this.ROI*years)/100.0;
    }
}
