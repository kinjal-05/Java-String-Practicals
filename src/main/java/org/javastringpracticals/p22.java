package org.javastringpracticals;

import java.util.stream.Collectors;

public class p22 {
    public static void main(String[] args)
    {
        String s="mistry kinjal bhaveshbhai";
        Character c='a';
        String t=s.chars().mapToObj(st->(char)st).filter(str->str!=c).map(stri->String.valueOf(stri)).collect(Collectors.joining());
        System.out.println(t);
    }
}
