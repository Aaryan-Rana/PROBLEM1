//WORKSHOP REGISTRATION AND INVOICE GENERATOR

import java.util.Scanner;
public class Problem1 {
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER PARTICIPANT NAME: ");
        String participantname = sc.nextLine();
        if(participantname == null){
            System.out.println("PARTICIPANT NAME SHOULD NOT BE BLANK");
        }
        System.out.println("ENTER SEAT COUNT: ");
        int seatcount = sc.nextInt();
        if(seatcount<1||seatcount>20){
            System.out.println("COUNT CANNOT BE LESS THAN 1 OR GREATER THAN 20");
        }
        System.out.println("SELECT CATEGORY: 1]STUDENT  2]PROFESSIONAL ");
        int category = sc.nextInt();
        if(category==1){
            System.out.println("STUDENT CATEGORY. YOUR AMOUNT IS 1200");
        }
        else if(category==2){
            System.out.println("PROFESIONAL CATEGORY. YOUR AMOUNT IS 2000");
        }
        else{
            System.out.println("INVALID CATEGORY");
        }
        double price;
        double subtotal;
        if(category==1){
            price = 1200;
            subtotal = seatcount*price;
            System.out.println("SUBTOTAL IS: "+subtotal);
        }
        else{
            price = 2000;
            subtotal = seatcount*price;
            System.out.println("SUBTOTAL IS: "+subtotal);
        }
        System.out.println("WANT EARLY BIRD ACCESS: 1]YES 2]NO");
        int earlybird = sc.nextInt();
        if(earlybird==1){
            System.out.println("SELECTED YES");
        }
        else if(earlybird==2){
            System.out.println("SELECTED NO");
        }
        else{
            System.out.println("SELECT A VALID CATEGORY");
        }
        System.out.println("\nINVOICE DETAILS:\n ");
        double earlydiscount;
        double amount;
        if(earlybird==1){
            earlydiscount = subtotal*0.10;
            System.out.println("EARLY DISCOUNT: "+earlydiscount);
        }
        else{
           earlydiscount = 0;
           System.out.println("NO EARLY DISCOUNT"); 
        }
        amount = subtotal-earlydiscount;
        System.out.println("YOUR AMOUNT: "+amount);
        double groupdiscount;
        Double taxable;
        if(seatcount>5){
            groupdiscount = amount*0.05;
            System.out.println("GROUP DISCOUNT: "+groupdiscount);
        }
        else{
            groupdiscount = 0;
            System.out.println("NO GROUP DISCOUNT");
        }
        taxable = amount-groupdiscount;
        System.out.println("TAXABLE AMOUNT: "+taxable);

        double gst;
        gst = taxable*0.18;
        System.out.println("GST: "+gst);

        double finalamount;
        finalamount = taxable+gst;
        System.out.println("YOUR FINAL AMOUNT IS :"+finalamount);
        sc.close();
        }
    }
