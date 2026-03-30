package org.javastringpracticals;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;

public class p28 {
    public static void main(String[] args)
    {
        String s="Mistry Kinjal Bhaveshbhai";
        s.chars().sorted().collect(Collectors.joining());
        System.out.println();
    }
}
