package org.javastringpracticals;

import java.util.stream.IntStream;

public class p2{
    public static void main(String[] args)
    {
        String s="madam";
        boolean f=IntStream.range(0,s.length()/2).allMatch(i->s.charAt(i)==s.charAt(s.length()-1-i));
        System.out.println(f);
    }
}
