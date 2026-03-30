package org.javastringpracticals;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class p8 {
    public static void main(String[] args)
    {
        String s="mistry kinjal bhaveshbhai";
        Map<Character,Long>mp=s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(mp);
    }
}
