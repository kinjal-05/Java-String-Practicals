package org.javastringpracticals;

import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.function.Function;
import java.util.stream.Collectors;

public class p10 {
    public static void main(String[] args)
    {
        String s="mistry kinjal bhaveshbhai";
        String re=s.chars().mapToObj(i->String.valueOf((char)i)).distinct().collect(Collectors.joining());
        System.out.println(re);
    }
}
