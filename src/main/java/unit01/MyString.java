package main.java.unit01;

public class MyString {
    public static void main(String[] args){
        String name = "Maxwell";
        
        char first = name.charAt(0); 
        char last = name.charAt(name.length()-1);
        
        Object [] name_string = 
            {"name", name,
            "first letter", first,
            "last letter", last};
        
        for(int i = 0; i < name_string.length; i+=2)
            {System.out.println("\n"+name_string[i]+" = "+name_string[i+1]);}
    }
}
