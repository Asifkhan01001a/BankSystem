public class Main {
    public static void main(String[] args) {
        hdfc hdfcFirst=new hdfc("sad",1000,"asif");
//        hdfcFirst.checkBalance("sam");
        hdfcFirst.checkBalance("sad");
        hdfcFirst.credit("sad",2000);
//        hdfcFirst.debit("sad",4000);
        hdfcFirst.debit("sad",3000);
        hdfcFirst.credit("sad",50000);
        System.out.println(hdfcFirst.rateOfInterest(5));

        hdfcFirst.changePin("sad","pin");
        hdfcFirst.credit("sad",5000);
        hdfcFirst.credit("pin",5000);
        hdfcFirst.credit("pin",5000);


        //*****************SBI **********************


        Sbi sbi=new Sbi("pass",1000,"wanted");

        sbi.checkBalance("pass");
        sbi.credit("pass",2000);
//        hdfcFirst.debit("pass",4000);
        sbi.debit("pass",3000);
        sbi.credit("pass",50000);
        System.out.println(sbi.rateOfInterest(5));

        sbi.changePin("pass","fail");
        sbi.credit("pass",5000);
        sbi.credit("fail",5000);
        sbi.credit("fail",5000);

    }
}
