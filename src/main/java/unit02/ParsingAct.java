package main.java.unit02;

import java.util.Arrays;

public class ParsingAct {
    public static void main(String[] args){
        String parsMe = "\t The.Quick.Brown.Fox.Jumped.Over.The.Lazy.Dog. ";
        String[] tokens = Parsmethod(parsMe);

        System.out.println(Arrays.toString(tokens));

    }

    public static String[] Parsmethod(String parsMe){
        String trimmed = parsMe.trim();
        String[] tokens = trimmed.split("[.]");
        return tokens;
    }
}
