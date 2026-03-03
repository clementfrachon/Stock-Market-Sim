package org.uob.a4;

import java.io.*;
import java.util.Scanner;

/**
 * Entry point for the Stock Terminal program.
 * Handles user input and command execution via the {@code Terminal} class.
 */
public class Main {

    protected static Portfolio portfolio;
    protected static Terminal terminal;

    public static void main(String[] args){
        portfolio = new Portfolio("Default");//"" is a placeholder until an actual portfolio name is entered
        terminal = new Terminal();

        System.out.println(terminal.start());//start message

        Scanner scanner = new Scanner(System.in);//for user input

        while (true){//main loop
            System.out.print(">> ");
            String input = scanner.nextLine().trim();

            if (input.toLowerCase().equals("quit")){
                break;
            }

            // Use enterCommand method to process the input
            String action = enterCommand(input);//passes the user's input to determine what action the program should run
            System.out.println(action);
        }
        scanner.close();
    }
    //Main method that starts the program. Initializes the terminal and reads user commands until "quit" is entered
    //simple, eg. new Terminal().run()


    public static String enterCommand(String command){
        //Parses and executes a user-entered command string.

        if (command.isEmpty()){//if user just presses enter, program will treat it as a tick
            String [] tick = {"tick"};//this is just to turn the command into an array
            return terminal.executeCommand(tick);
        }else{
            //splits user input into individual sections while getting rid of spaces
            String[] input = command.split(" ");
            return terminal.executeCommand(input);
        }

        //Parameters:
        //command - the full input line from the user
        //Returns:
        //the result message from the Terminal after executing the command
    }
}

//javac org/uob/a4/*.java



//in src:
//cd /jupyter/work/oop_resit/oop_2024_part4_template/src
//javac org/uob/a4/*.java
//java org.uob.a4.Main