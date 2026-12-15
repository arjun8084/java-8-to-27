package org.practice;

import java.util.Comparator;

public class LambdaExpressions {
    static void main(String[] args) {
        /*A Lambda is a short anonymous function.
         *It replaces a lot of anonymous inner classes*/

        // Before
        Comparator<String> c = new Comparator<String>(){
            public int compare(String s1, String s2) { return s1.length() - s2.length();}
        };

        // After
        Comparator<String> comp = (a, b) -> a.length() - b.length();

        /*
         * Syntax is (params) -> Expression or (params) -> {Statements;}
         * Variable Capture: A lambda can access local variables only if they are effectively final (never reassigned).
         * In Lambda, this refers to the enclosing class object. In anonymous class, this refers to the anonymous object.
         * Under the hood, Lambdas compile through invokedynamic. Not into a separate .class file.
         */
    }
}
