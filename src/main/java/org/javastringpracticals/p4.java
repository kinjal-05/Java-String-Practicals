package org.javastringpracticals;

public class p4 {
    public static void main(String[] args)
    {
        String s="12djjdewj@mklmdkls323%^*&^*&jkdsjhfkj";
        long num1=s.chars().filter(Character::isDigit).count();
        long num2=s.chars().filter(Character::isLetter).count();
        long num3=s.length()-num1-num2;
        System.out.println(num1+" "+num2+" "+num3);
    }
}
