package com.optionals.Example01;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        
        Optional<String> name = Optional.of("Fernanda");
        
        if( name.isPresent() ){
            System.out.println("El nombre esta presente b ");
        }
        String value = "Paola";
        Optional<String> nick = Optional.ofNullable(value);
        Optional<String> empty = Optional.empty();
        
        
        if ( empty.isPresent() ) {
            System.out.println("El nombre esta presente b ");
            
        }else{
            System.out.println("vacio");
        }

        Optional<String> greeding = Optional.of("Hola mundo ");

        greeding.ifPresent( ( message ) -> System.out.println("Soy Andrew: " + message));
    }
}