import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        String filePath = "words.txt";
        ArrayList<String> wordsArray = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String line;
            while((line = reader.readLine()) != null){
                wordsArray.add(line);
            }
        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }catch(IOException e){
            System.out.println("Something went wrong!");
        }
        Random random = new Random();

        String word = wordsArray.get(random.nextInt(wordsArray.size()));

        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0;

        for(int i = 0; i < word.length(); i++){
            wordState.add('_');
        }
        System.out.println("Hangman!");

        while(wrongGuesses < 6){
            System.out.println(getHangmanArt(wrongGuesses));
            System.out.println("Word: ");
            for(char c : wordState){
                System.out.print(c + " ");
            }
            System.out.println();
            System.out.print("guess a letter: ");
            char guess = scanner.next().toLowerCase().charAt(0);
            if(word.indexOf(guess) >= 0){
                System.out.println("correct guess!\n");
                for(int i = 0; i < word.length(); i++){
                    if(word.charAt(i) == guess){
                        wordState.set(i, guess);
                    }
                }

                if(!wordState.contains('_')){
                    System.out.println(getHangmanArt(wrongGuesses));
                    System.out.println("You won!");
                    System.out.println("the word was "+word);
                    break;
                }
            }else{
                wrongGuesses++;
                System.out.println("wrong guess!\n");
            }
        }
        if(wrongGuesses == 6){
            System.out.println(getHangmanArt(6));
            System.out.println("You lost...");
            System.out.println("the word was "+word);
        }
        scanner.close();
    }
    static String getHangmanArt(int wrongGuesses){
        return switch(wrongGuesses){
            case 1 -> """

                     +---+
                     |   |
                     O   |
                         |
                         |
                         |
                    =========
                   """;
            case 2 -> """
                    
                    +---+
                    |   |
                    O   |
                    |   |
                    |
                   
                    =========
                   """;
            case 3 -> """
                    
                    +---+
                    |   |
                    O   |
                   /|
                    |
                   
                    =========
                   """;
            case 4 -> """
                    
                    +---+
                    |   |
                    O   |
                   /|\\  |
                    |
                   
                    =========
                   """;
            case 5 -> """
                      
                      +---+
                      |   |
                      O   |
                     /|\\  |
                      |   |
                     /    |
                    =========
                   """;
            case 6 -> """
                      
                      +---+
                      |   |
                      O   |
                     /|\\  |
                     / \\  |
                          |
                    =========
                   """;
            default -> """
                     
                     +---+
                     |   |
                         |
                         |
                         |
                         |
                    =========
                   """;
        };
    }
}
