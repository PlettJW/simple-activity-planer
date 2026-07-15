//-----------------------------------------
// NAME		: Joseph Plett
// STUDENT NUMBER	: 790 7588
// COURSE		: COMP 2150
// INSTRUCTOR	: Franklin Bristow
// ASSIGNMENT	: assignment # 1
// QUESTION	: question # all
//
// REMARKS: an activity tracker
//  the program reads in a file from the name given by the user through console
//  program executes the commands given in the file to create and list different activities
//-----------------------------------------
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {

        System.out.printf("Welcome to the COMP 2150 Activity Tracker.");
        System.out.printf("\nPlease enter the name of the file with your activities:");
        final Scanner stdin = new Scanner(System.in);
        String fileName = stdin.nextLine();
        stdin.close();

        ActivityList activeList = new ActivityList();

        try {
            fileInput(fileName, activeList);
        } catch (IOException e) {
            System.out.printf("\nthe file:\"%s\" could not be found!",fileName);
        }

        System.out.printf("\n   ~program closing~");
    }

    public static void fileInput(String fileName, ActivityList activities) throws IOException {

        final Scanner fileIn = new Scanner(Files.newInputStream(Path.of(fileName)));
        System.out.printf("\nGoing to read [%s]",fileName);
        String line;
        String[] tokens;    // The elements from a line of input.

        //this loop will read in each line and pass it off to the command reader
        while (fileIn.hasNextLine()) {
            //read the line
            line = fileIn.nextLine();
            //divide it into tokens
            tokens = line.split("\\s+");
            System.out.printf("\n\n>>>%s",line);
            commandReader(tokens, activities);
        }

        fileIn.close();
    }

    //this function will take the tokens from file input and issue the actual commands
    public static void commandReader(String[] tokens, ActivityList activities)
    {
        //construct the given thing
        if(tokens[0].equals("CYCLING")){
            Activity temp = new Cycling(tokens[0],tokens[1],tokens[2],LocalDate.parse(tokens[3]), Duration.parse(tokens[4]),Integer.parseInt(tokens[5]),Integer.parseInt(tokens[6]));
            System.out.printf("\nAdding activity...");
            temp.print();
            activities.addActivity(temp);
        }
        else if(tokens[0].equals("WALKING")) {
            Activity temp = new Walking(tokens[0],tokens[1],tokens[2],LocalDate.parse(tokens[3]), Duration.parse(tokens[4]),Integer.parseInt(tokens[5]),Integer.parseInt(tokens[6]));
            System.out.printf("\nAdding activity...");
            temp.print();
            activities.addActivity(temp);
        }
        else if(tokens[0].equals("RUNNING")) {
            Activity temp = new Running(tokens[0],tokens[1],tokens[2],LocalDate.parse(tokens[3]), Duration.parse(tokens[4]),Integer.parseInt(tokens[5]),Integer.parseInt(tokens[6]));
            System.out.printf("\nAdding activity...");
            temp.print();
            activities.addActivity(temp);
        }
        else if(tokens[0].equals("SWIMMING")) {
            Activity temp = new Swimming(tokens[0],tokens[1],tokens[2],LocalDate.parse(tokens[3]), Duration.parse(tokens[4]),Integer.parseInt(tokens[5]),Integer.parseInt(tokens[6]));
            System.out.printf("\nAdding activity...");
            temp.print();
            activities.addActivity(temp);
        }
        else if(tokens[0].equals("QUERY")) {
            if(tokens[1].equals("ACTIVITY")){
                activities.QActivity(tokens[2]);
            }
            else if(tokens[1].equals("TOTAL_TIME")) {
                activities.QTotalT();
            }
            else if(tokens[1].equals("BETWEEN")) {
                LocalDate startD;
                LocalDate endD;
                //parse in the start and end date
                //check for today keyword
                if(tokens[2].equals("today") || tokens[2].equals("TODAY")) {
                    startD = LocalDate.now();
                }
                else {
                    startD = LocalDate.parse(tokens[2]);
                }

                //check for today keyword
                if(tokens[3].equals("today") || tokens[3].equals("TODAY")) {
                    endD = LocalDate.now();
                }
                else {
                    endD = LocalDate.parse(tokens[3]);
                }

                activities.QBetween(startD,endD);
            }

        }

    }

}