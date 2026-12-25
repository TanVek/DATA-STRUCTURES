import java.util.*;
public class InsertPlusSolution {
      public static void main(String[] args) {
         ArrayList<String> list = new ArrayList<>(
            List.of("one", "two", "three", "four") );
         System.out.println("list = " + list);

         //iterate through the array and skip the element
         for (int i = 0; i < list.size(); i+=2)//.... YOUR CODE HERE ....
            list.add(i, "+");
         System.out.println("updated list = " + list);
    }
}
