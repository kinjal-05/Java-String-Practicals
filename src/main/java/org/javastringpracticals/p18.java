package org.javastringpracticals;

public class p18 {
    public static void main(String[] args)
    {
        String s="Kinjal Mistry Bhaveshbhai";
        char[] arr=new char[s.length()];
        for(int i=0;i<s.length();i++)
        {
            arr[i]=s.charAt(i);
        }
        for(char c:arr)
        System.out.println(c+" ");
    }
}
