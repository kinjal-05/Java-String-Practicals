package org.javastringpracticals;

import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class p13 {
    public static void main(String[] args)
    {
        String s="mistrykinjalbhaveshbhai";
        Character ans=s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting())).entrySet().stream().filter(e->e.getValue()>1).map(e->e.getKey()).findFirst().orElse('A');
        System.out.println(ans);
    }
}
