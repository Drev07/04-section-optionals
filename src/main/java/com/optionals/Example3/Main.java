package com.optionals.Example3;

import java.util.Optional;

public class Main {

    public static void main( String[] args ){
        //example whit map
        Optional<String> name = Optional.of( "              AnDrew          ");
        // Optional<String> name = Optional.empty();
        // Optional<String> nameUpperCase = name.map( ( String n ) -> n.toUpperCase() );
        String nameUpperCase = name
        .map( String :: trim)
        .map( String :: toUpperCase )
        .orElse("Sin nombre")
        ;

        // System.out.println("User name " + nameUpperCase );


        //Example whit faltMap
        Optional<Optional<String>> optionalOfOptional = Optional.of(Optional.of("Valor interno"));
        // Optional<Optional<String>> optionalOfOptional = Optional.of(Optional.empty());

        //FlatMap aplana el resultado
        Optional<String> resultMap = optionalOfOptional.flatMap( ( Optional<String> op ) -> op );

        // System.out.println(resultMap);



        // FILTER

        Optional<String> dni = Optional.of("1234567");

        /*
         * startsWith
         * Filtra por el primer digito o careter de una cadena 
         */
        Optional<String> result = dni.filter( ( String d ) -> d.startsWith("1"));

        // System.out.println("DNI: " + result.orElse("No valido"));

        Optional<String> emial = Optional.ofNullable("    andrew@g.com    ");

        emial.map(String :: trim )
        .filter( ( String e ) -> e.contains("@" ))
        .ifPresent( ( String message ) -> System.out.println(" Enviando correo a: " + message));
    }
}
