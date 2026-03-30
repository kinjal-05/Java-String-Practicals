package org.javastringpracticals;

import java.util.Arrays;
import java.util.stream.Collectors;

public class p15 {
    public static void main(String[] args)
    {
        String s="Mistry Kinjal Bhaveshbhai";
        String t= Arrays.stream(s.split(" ")).map(st-> new StringBuffer(st).reverse().toString()).collect(Collectors.joining(" "));
        System.out.println(t);
    }
}
