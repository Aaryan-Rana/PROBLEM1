//STUDENT ASSESMENT AND RESLUT ANALYSIS

import java.util.Scanner;

public class Problem3 {
        static int calctotal(int[]marks){
            int total = 0;
            for(int i=0;i<5;i++){
                total = total+marks[i];
            }
            return total;
        }
        static double clacavg(int total){
            return total/5.0;
        }
        static boolean checkpass(int[]marks){
            for(int i = 0;i<5;i++){
                if(marks[i]<35){
                    return false;
                }
            }
            return true;
        }
        static String clacgrade(double avg,boolean pass){
            if(!pass){
                return "F";
            }
            else if(avg>=85){
                return "A";
            }
            else if(avg>=70){
                return "B";
            }
            else if(avg>=55){
                return "C";
            }else{
                return "D";
            }
        }
        static void findhighestlowest(int[]marks,String[] subjects){
            int highest = marks[0];
            int lowest = marks[0];
            for(int i=0;i<5;i++){
                if(marks[i]>highest){
                    highest=marks[i];
                }
                if(marks[i]<lowest){
                    lowest=marks[i];
                }
            }
            System.out.println("HIGHEST MARKS: "+highest);
            System.out.println("HIGHEST SUBJECT(s): ");
            for(int i =0;i<5;i++){
                if(marks[i]==highest){
                    System.out.println(subjects[i]);
                }
            }
            System.out.println("LOWEST MARKS: "+lowest);
            System.out.println("LOWEST SUBJECT(s): ");
            for(int i=0;i<5;i++){
                if(marks[i]==lowest){
                    System.out.println(subjects[i]);
                }
            }
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER STUDENT NAME: ");
        String name = sc.nextLine();
        if(name.trim().isEmpty()){
            System.out.println("INVALID STUDENT NAME");
        }
        int[]marks=new int[5];
        String[]subjects={"JAVA","DATABASE","WEB TECHNOLOGY","COMPUTER NETWORKS","SOFTWARE TESTING"};
        for(int i=0; i<5; i++){
            System.out.println("ENTER "+subjects[i]+" MARKS");
            marks[i]=sc.nextInt();
            if(marks[i]<0||marks[i]>100){
                System.out.println("INVALID MARKS");
                sc.close();
                return;
            }
        }
        int total = calctotal(marks);
        double avg = clacavg(total);
        boolean pass = checkpass(marks);
        String grade = clacgrade(avg, pass);
        System.out.println("\n======STUDENT RESULT======\n");
        System.out.println("STUDENT NAME: "+name);
        System.out.println("TOTAL MARKS: "+total);
        System.out.println("AVERAGE: "+avg);

        if(pass){
            System.out.println("STATUS: PASS");
        }
        else{
            System.out.println("STATUS: FAIL");
        }
        System.out.println("GRADE: "+grade);

        findhighestlowest(marks, subjects);
        sc.close();
    }
}
