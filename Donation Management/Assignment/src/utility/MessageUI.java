package utility;

/**
 *
 * @author Kat Tan
 */
public class MessageUI {

    public static void displayInvalidChoiceMessage() {
        System.out.println("\nInvalid choice");
    }

    public static void displayExitMessage() {
        System.out.println("\nExiting system");
    }

    public static boolean choiceValidation(int min, int choice, int max) {
        if (choice < min || choice > max) {
            System.out.println("error");
            return false;
        }
        return true;
    }

    public static void distributeSuccess() {
        System.out.println("Distribution created successfully.");
    }
    
    public static void distributeUpdateSuccess() {
        System.out.println("Distribution updated successfully.");
    }
    
    public static void distributionDeleteSuccess(){
        System.out.println("Distribution removed successfully.");
    }

    public static void distributeFail() {
        System.out.println("Distribution creation failed. Insufficient stock or items not available.");
    }
    
    public static void distributionNotFound(){
        System.out.println("Distribution not found. Please try again.");
    }
    
    public static void invalidItem(){
        System.out.println("Invalid Item.");
    }

    public static boolean cashDonationValidation(double cash) {
        if (cash <= 5) {
            System.out.println("Minimium is RM5!!!");
            return false;
        }
        return true;
    }

}
