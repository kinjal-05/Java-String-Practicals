package org.javastringpracticals;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class p26 {
    public static void main(String[] args)
    {
        String s="Mistry Kinjal Bhaveshbhai";
        String ans= Arrays.stream(s.split(" ")).max(Comparator.comparing(String::length)).get();
        System.out.println(ans);
    }
}
