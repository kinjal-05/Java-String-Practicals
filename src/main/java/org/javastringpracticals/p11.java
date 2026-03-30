package org.javastringpracticals;

import java.util.function.Function;
import java.util.stream.Collectors;

public class p11 {
    public static void main(String[] args)
    {
        String s1="eat";
        String s2="tea";
        String t1=s1.chars().sorted().mapToObj(s->String.valueOf((char)s)).collect(Collectors.joining());
        String t2=s1.chars().sorted().mapToObj(s->String.valueOf((char)s)).collect(Collectors.joining());
        System.out.println(t1.equals(t2));
    }
}
