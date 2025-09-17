package com.calculator;

import java.util.Scanner;

public class UserIO {
   private Calculator calculator = new Calculator();
   public void start()
   {
       Scanner sc = new Scanner(System.in);
       System.out.println("calculator");
       System.out.println(" Enter First Number");
       double firstNumber = sc.nextDouble();
       System.out.println("Enter Second Number");
       double secondNumber = sc.nextDouble();
       System.out.println("enter valid operation(+,-,/,*)");
       String operation = sc.next();
       double result = 0;
       switch(operation)
           {
           case "+": result = calculator.add(firstNumber,secondNumber);
           break;
               case "-": result = calculator.sub(firstNumber,secondNumber);
               break;
               case "*": result = calculator.mul(firstNumber,secondNumber);
               break;
               case "/": result = calculator.div(firstNumber,secondNumber);
               break;
               default:
                   System.out.println("Invalid operation");
                   return;
           }
           System.out.println("result: " + result);
           sc.close();
   }

}
