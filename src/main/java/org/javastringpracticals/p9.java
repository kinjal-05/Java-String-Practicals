package org.javastringpracticals;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class p9 {
    public static void main(String[] args)
    {
        String s="mistry kinjal bhaveshbhai";
        List<Character> ls=s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter(c->c.getValue()>1).map(c->c.getKey()).collect(Collectors.toUnmodifiableList());
        System.out.println(ls);
    }
}
