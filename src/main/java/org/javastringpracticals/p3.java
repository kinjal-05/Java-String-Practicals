package org.javastringpracticals;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class p3 {
    public static void main(String[] args)
    {
        String s="kinjalmistry";
        String t="aeiou";
        Map<Boolean,Long> mp=s.chars().boxed().collect(Collectors.partitioningBy(i->t.indexOf(i)!=-1,Collectors.counting()));
        System.out.println(mp);
    }
}
