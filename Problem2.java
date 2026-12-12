//ACADEMY MONTHLY TRAINER SALARY PROCESSOR.

import java.util.Scanner;
public class Problem2 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("ENTER TRAINER NAME: ");
       String name = sc.nextLine();
       System.out.println("ENTER BASE SALARY: ");
       Double salary = sc.nextDouble();
       System.out.println("ENTER WORKING DAYS: ");
       int workingdays = sc.nextInt();
        System.out.println("ENTER DAYS PRESENT: ");
       int presentdays = sc.nextInt();
        System.out.println("ENTER PAID LEAVE: ");
       int paidleave = sc.nextInt();
       double payabledays;
       double dailyrate;
       double attendance;
       double gross;
       double finalamount;
       double penalty;

       if(name==null){
        System.out.println("TRAINER NAME CANNOT BE BLANK.");
       }
       else if(salary<=0){
        System.out.println("INVALID BASE SALARY");
       }
       else if(workingdays<1||workingdays>31){
        System.out.println("INVALID WORKING DAYS");
       }
       else if(presentdays<0||paidleave<0){
        System.out.println("INVALID ATTENDANCE");
       }
       else if(presentdays+paidleave>workingdays){
        System.out.println("EXCESS LEAVE OR ATTENDANCE");
       }
       else{
        payabledays = presentdays+paidleave;
        dailyrate = salary/workingdays;
        attendance = (payabledays/workingdays)*100;
        if(payabledays<workingdays*0.75){
            penalty = salary*0.02;
        }
        else{
            penalty=0;
        }
        gross=dailyrate*payabledays;
        finalamount=gross-penalty;
        if(finalamount<=0){
            finalamount=0;
        }
        System.out.println("TRAINER NAME: "+name);
        System.out.println("DAILY RATE: "+dailyrate);
        System.out.println("PAYABLE DAYS: "+payabledays);
        System.out.println("ATTENDANCE: "+attendance+"%");
        System.out.println("GROSS: "+gross);
        System.out.println("PENALTY: "+penalty);
        System.out.println("FINAL AMOUNT: "+finalamount);
       }
       sc.close(); 
    }
}
