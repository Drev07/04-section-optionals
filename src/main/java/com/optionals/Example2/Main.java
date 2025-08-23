package com.optionals.Example2;

import java.util.Optional;
import java.util.Scanner;

public class Main {

    public static void main( String[] arg ){
        // Scanner scanner = new Scanner(System.in);

        // System.out.println("Ingrese su nombre ");

        // String name = scanner.nextLine();
        
        // Optional<String> optionalName = Optional.empty();
        
        // if( name.isEmpty() ){
        //     name = optionalName.orElse("Invitado");
        // }
        
        // String name = scanner.nextLine();
        // System.out.println(name);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese su nombre ");

        String nameInput = scanner.nextLine();

        Optional<String> optional = Optional.ofNullable( nameInput)
        .filter( (String name ) -> !name.isEmpty() );

        String name = optional.orElseGet( () -> "Invitado" );

        String nameError = optional.orElseThrow( () -> new IllegalStateException("Error ...") );

        System.out.println(nameError
        );

        scanner.close();
    }
}
