package org.javastringpracticals;

public class p21 {
    public static void main(String[] args)
    {
        String s="mistry kinjal bhaveshbhai";
        Character c='a';
        long num=s.chars().mapToObj(t->(char)t).filter(t->t==c).count();
        System.out.println(num);
    }
}
