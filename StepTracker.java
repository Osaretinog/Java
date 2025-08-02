package AnyHowPractice;
import java.util.Scanner;
public class StepTracker {
    static int totalSteps = 0;

    public static void  addSteps(int steps){
        totalSteps += steps;
    }

    public static int checkTotalSteps(){
        return totalSteps;
    }

    public static void checkGoal(){
        if (totalSteps >= 10000){
            System.out.println("your goal" +totalSteps);
        } else {
            System.out.println("You haven't reached your goal yet! keep going.");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter morning steps: ");
        int morning = input.nextInt();
         addSteps(morning);

        System.out.println("Enter afternoon steps: ");
        int afternoon = input.nextInt();
        addSteps(afternoon);

        System.out.println("Enter evening steps: ");
        int evening = input.nextInt();
        addSteps(evening);

        System.out.println("Total steps: " + checkTotalSteps());
        checkGoal();





        input.close();
    }


}
