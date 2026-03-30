package org.javastringpracticals;

import java.util.stream.IntStream;

public class p17 {
    public static void main(String[] args)
    {
        String s1="Hello";
        String s2="Hello";
        boolean f=s1.length()==s2.length() && IntStream.range(0,s1.length()).allMatch(i->s1.charAt(i)==s2.charAt(i));
        System.out.println(f);
    }
}
