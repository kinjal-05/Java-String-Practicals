package org.javastringpracticals;

import java.util.ArrayList;
import java.util.List;

public class p24 {
    public static void main(String[] args)
    {
        String s="mistry kinjal bhaveshbhai";
        List<String> ls=new ArrayList<>();
        String t="";
        for(char c:s.toCharArray())
        {
            if(c==' ')
            {
                ls.add(t);
                t="";
            }
            else
            {
                t+=c;
            }
        }
        ls.add(t);
        System.out.println(ls);
    }
}
