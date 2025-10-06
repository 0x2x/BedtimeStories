package org.nigel;

import javax.sound.sampled.Line;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void main() {
        try {
            ArrayList<File> fileReaderArrayList = new ArrayList<>();
            Scanner scan = new Scanner(System.in);
            boolean foundBook = false;

            System.out.println("==books==");
            System.out.println("\tgoldilocks.txt");
            System.out.println("\thansel_and_gretel.txt");
            System.out.println("\tmary_had_a_little_lamb.txt");

            System.out.print("What book would you want to read?");
            String StoryChoice = scan.nextLine();

            fileReaderArrayList.add(new File("goldilocks.txt"));
            fileReaderArrayList.add(new File("hansel_and_gretel.txt"));
            fileReaderArrayList.add(new File("mary_had_a_little_lamb.txt"));

            for (int i = 0; i < fileReaderArrayList.size(); i++) {
                if(fileReaderArrayList.get(i).getName().equalsIgnoreCase(StoryChoice) || fileReaderArrayList.get(i).getName().startsWith(StoryChoice)) { // allows users to either put in the full file name or start typing out the match.
                    System.out.println();
                    int LineNumber = 0;
                    FileReader reader = new FileReader(fileReaderArrayList.get(i));
                    BufferedReader bufReader = new BufferedReader(reader);
                    String input;

                    while((input = bufReader.readLine()) != null) {
                        ++LineNumber;
                        System.out.printf("%d. %s\n", LineNumber, input);
                    }
                    bufReader.close();
                    foundBook = true;
                }

            }
        if(!foundBook) {
            System.out.printf("Could not find the provided book: %s", StoryChoice);
        }
        }catch(IOException e) {
            e.printStackTrace();
        }
    }
}
