/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.salvador.ejercicios.ejercicioglobalahorcado;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author littlejxmmy
 */
public class EjercicioGlobalAhorcado_JMM {
    
    public static void main(String[] args) {
        
        juegoAhorcado();
    }
    
    public static void juegoAhorcado() {
       
        ArrayList<String> words = new ArrayList<>();
        
        words.add("pizza");
        words.add("manzana");
        words.add("automovil");
        words.add("helicoptero");
        words.add("ordenador");
        words.add("personaje");
        
        for (String i : words) {
        }
        
        Random random = new Random();
        
        String word = words.get(random.nextInt(words.size()));
        
        Scanner scanner = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0;
        
        for(int i = 0; i < word.length(); i++) {
            wordState.add('_');
        }
        
        System.out.println("***********************");
        System.out.println("Bienvenido al Ahorcado!");
        System.out.println("***********************");
        
        while(wrongGuesses < 6) {
            
            System.out.println(getAhorcadoArt(wrongGuesses));
            
            System.out.println("Palabra: ");

            for(char c : wordState) {
                System.out.print(c + " ");
            }
            
            System.out.println();

            System.out.println("Adivina una letra: ");
            char guess = scanner.next().toLowerCase().charAt(0);

            if(word.indexOf(guess) >= 0) {
                System.out.println("Letra correcta!");

                for(int i = 0; i < word.length(); i++) {
                    if(word.charAt(i) == guess) {
                        wordState.set(i, guess);
                    }
                }
                
                if(!wordState.contains('_')) {
                    System.out.println(getAhorcadoArt(wrongGuesses));
                    System.out.println("VICTORY!");
                    System.out.println("La palabra era: " + word);
                    break;
                }

            } else {
                wrongGuesses++;
                System.out.println("Ohh es incorrecta!");
            }
        }
        
        if(wrongGuesses >= 6){
            System.out.println(getAhorcadoArt(wrongGuesses));
            System.out.println("GAME OVER!");
        }
        
        scanner.close();

    }
    static String getAhorcadoArt(int wrongGuesses) {
        
        return switch(wrongGuesses) {
            case 0 -> """
                      
                      
                      
                      """;
            case 1 -> """
                       o
                        
                      
                      """;
            case 2 -> """
                       o
                       | 
                      
                      """;  
            case 3 -> """
                       o
                      /| 
                      
                      """; 
            case 4 -> """
                       o
                      /|\\ 
                      
                      """; 
            case 5 -> """
                       o
                      /|\\ 
                      /
                      """;   
            case 6 -> """
                       o
                      /|\\ 
                      / \\
                      """; 
            default -> "";
        };
    }
}
