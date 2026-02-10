/*
 * Name: Michaela Booker
 * Course: CSC 135
 * Project: Payroll Statement
 * File name: NetPay
 */

import java.util.Scanner;

public class NetPay {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //variables
        
        int hours_worked;
        float hourly_pay;
        float fed_tax_withhold;
        float state_tax_withhold;
        
        Scanner scan = new Scanner(System.in); 
        
        //Prompting user
        System.out.println("Enter your full name: ");
        
        System.out.println("Enter the number of hours worked this week: ");
        
        System.out.println("Enter the hourly pay rate: ");
        
        
        System.out.println("Enter the federal tax withholding: ");
        
        
        System.out.println("Enter the state tax withholding: ");
        
        
        hours_worked = scan.nextInt();
        hourly_pay = scan.nextFloat();
        fed_tax_withhold = scan.nextFloat();
        state_tax_withhold = scan.nextFloat();
        
        //calculations
        
        float gross_pay = (float)hourly_pay*hours_worked;
        float fed_withholding = (float)gross_pay*fed_tax_withhold;
        float state_withhold = (float)gross_pay*state_tax_withhold;
        float total_deduction = (float)fed_withholding+state_withhold;
        float netpay = (float)gross_pay-total_deduction;
        
        //printing to screen
        System.out.println("Employee name: ");
        System.out.println("Hours worked: "+hours_worked);
        System.out.println("Pay rate: "+hourly_pay);
        System.out.println("Gross pay: "+gross_pay);
        System.out.println("Deduction: \n Federal withholding: "+fed_withholding+"\n State withholding: "
                +state_withhold+ "\n Total deduction: "+total_deduction);
        System.out.println("Net Pay: "+netpay);
        
        
        
    }
    
}
