package org.example.input;

import java.util.*;


public class SumtheInputs {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        int a=scanner.nextInt();
//        System.out.println("A is:"+ a);
        int b=scanner.nextInt();
//        System.out.println("B is :"+b);
        int sum = a+b;
        System.out.println(sum);
    }
}
