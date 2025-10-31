public class Main {
    public static void main(String[] args) throws InterruptedException {
        hdfc hdfcFirst=new hdfc("sad",1000,"asif");
//        hdfcFirst.checkBalance("sam");
        hdfcFirst.checkBalance("sad");
        hdfcFirst.credit("sad",2000);
        hdfcFirst.debit("sad",4000);

    }
}
