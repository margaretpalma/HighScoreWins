package com.pluralsight;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

//Integer.parseInt()
//prompt user for game score

        Scanner scanner = new Scanner(System.in);
        System.out.println("Input Game Score: ");
        System.out.println("Input as Team1:Team2|Score1: Score2");
        String input = scanner.nextLine();

        String[] parts = input.split("\\|");
        String teamsPart = parts[0];         //before | (Team 1:Team 2)
        String scorePart = parts[1];        //after | (Score 1: Score 2)

        String[] teams = teamsPart.split(":");  // splitting teams
        String[] scores = scorePart.split(":"); //splitting scores

        int score1 = Integer.parseInt(scores[0]); //string to int
        int score2 = Integer.parseInt(scores[1]);//string to int

        String winner;

        if(score1 > score2) {
            winner = teams[0]; //team 1 wins
        } else if (score2 > score1) {
            winner = teams[1];
        } else {
           winner = "Tie.";
        }

        System.out.println("The winner is: " + winner);
        scanner.close();

    }
}