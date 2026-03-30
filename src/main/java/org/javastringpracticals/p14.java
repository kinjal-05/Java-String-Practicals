package org.javastringpracticals;

import java.util.stream.Collectors;

public class p14 {
    public static void main(String[] args)
    {
        String s="Mistry Kinjal Bhaveshbhai";
        String t=s.chars().mapToObj(c->(char)c).map(c->c==' '?"%20":String.valueOf(c)).collect(Collectors.joining());
        System.out.println(t);
    }
}
