package org.javastringpracticals;

import java.util.Arrays;

public class p7 {
    public static void main(String[] args)
    {
        String s="Mistry Kinjal Bhaveshbhai";
        long num= Arrays.stream(s.split(" ")).count();
        System.out.println(num);
    }
}
