package com.pluralsight;

public class HighscoreWins {
    public static void main(String[] args) {
        String userInput = "Home:Visitor|21:9";

        System.out.println("What is your score? ");
        //Splitting the Teams
        String[] split1 = userInput.split("\\|");
        String[] teams = split1[0].split(":");
        //Splitting the scores
        String[] scores = split1[1].split(":");


        if (Integer.parseInt(scores[0]) > Integer.parseInt(scores[1])) {
            System.out.println(teams[0] + " has won the game with a score of " + scores[0]);
        } else if (Integer.parseInt(scores[0]) == Integer.parseInt(scores[1])) {
            System.out.println("It is a Tie!");
        } else {
            System.out.println(teams[1] + "Has won the game with a score of " + scores[1]);
        }
//
//        System.out.println(scores[0]);
//        System.out.println(scores[1]);

    }
}


//String teamString = split1[0];
//        String scoreString = split1[1];
//
//        System.out.println(teamString);
//
//        String[] teamStrings = teamString.split(":");
//        System.out.println(teamStrings[1]);


