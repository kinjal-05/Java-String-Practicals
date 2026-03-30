package org.javastringpracticals;

import java.util.stream.Collectors;

public class p6 {
    public static void main(String[] args)
    {
        String s=" ki nj al    mistr y ";
        String t=s.chars().filter(c->!Character.isWhitespace(c)).mapToObj(c->String.valueOf((char)c)).collect(Collectors.joining());
        System.out.println(t);
    }
}
