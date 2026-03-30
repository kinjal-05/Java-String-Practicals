package org.javastringpracticals;

import java.util.Arrays;
import java.util.Comparator;

public class p27 {
    public static void main(String[] args)
    {
        String s="My Name Is Mistry Kinjal Bhaveshbhai";
        String re= Arrays.stream(s.split(" ")).min(Comparator.comparing(String::length)).get();
        System.out.println(re);
    }
}
