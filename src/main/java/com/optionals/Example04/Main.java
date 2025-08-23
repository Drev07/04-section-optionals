package com.optionals.Example04;

import java.util.List;
import java.util.Optional;

public class Main {

    public static void main( String[] args ){
        List<String> names = List.of( "Juan", "Ana", "Andrea", "Teddy", "Ricardo");

        Optional<String> first = names.stream().findFirst();

        first.ifPresent(  ( String name )  -> System.out.println(" El primer nombre es " + name ));

        //example 2

        List<String> emtyList = List.of("");

        Optional<String> firstEmpty = emtyList.stream().findFirst();

        System.out.println("Esta presente? " + firstEmpty.isPresent());


        //Example 3
         record products( String name, double price );
         

        try{
           
        }catch( Exception e ){
            e.printStackTrace();
        }

    }
}
