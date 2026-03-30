package org.javastringpracticals;

import java.util.stream.Collectors;

public class p20 {
    public static void main(String[] args)
    {
        String s="Hello Dipika";
        String t=s.chars().mapToObj(c->
            Character.isUpperCase(c)?String.valueOf((char)Character.toLowerCase(c)):String.valueOf((char)Character.toUpperCase(c))
        ).collect(Collectors.joining());
        System.out.println(t);
    }
}
