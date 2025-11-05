import java.util.Scanner;
import java.util.UUID;

public class Sbi implements BankInfo{


    private String acNo;
    private String passWord;
    private int balance;
    private String name;
    private final double ROI;
    private String bankName;

    Sbi(String passWord,int balance,String name){
        this.passWord=passWord;
        this.balance=balance;
        this.name=name;
        this.ROI=7.2;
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
            System.out.println("Your current balance is "+balance);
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

        if(this.passWord.equals(passWord) && amount<=balance){

            balance-=amount;

            System.out.println("collect your cash");

            System.out.println("Your current balance is "+balance);

            System.out.println("***********thank for visiting SBI bank**********");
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
            System.out.println("**********thank for visiting SBI bank**************");
        }


    }

    @Override
    public void changePin(String oldPass, String newPass){


        if(!this.passWord.equals(oldPass)){
            System.out.println("Enter valid pass");
        }

        this.passWord=newPass;
        System.out.println("Password changed succesfully");
        System.out.println("thank for visiting SBI bank");
    }

    @Override
    public double rateOfInterest(int years) {
        return (this.balance*this.ROI*years)/100.0;
    }
}
