package org.javastringpracticals;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class p23 {
    public static void main(String[] args)
    {
        String s="hello world";
        int pos=5;
        char c='@';
        System.out.printf(new StringBuilder(s).insert(pos,c).toString());
        System.out.println();
        String t= IntStream.range(0,s.length()).mapToObj(st->st==pos ? String.valueOf(c) : String.valueOf(s.charAt(st))).collect(Collectors.joining());
        System.out.println(t);
    }
}
