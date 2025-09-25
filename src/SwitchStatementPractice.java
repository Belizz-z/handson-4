/**
 * Hands-On Practice: Switch Statement
 *
 * LEARNING OBJECTIVES:
 * 1. Understand switch statement syntax
 * 2. Practice using switch with different data types
 * 3. Learn when to use switch vs if-else if
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Try different values to test all cases
 */

public class SwitchStatementPractice {
    public static void main(String[] args) {
        System.out.println("=== SWITCH STATEMENT EXERCISES ===\\n");

        // TODO 1: Day of Week
        // Write a switch statement for day numbers (1-7):
        // 1: "Monday", 2: "Tuesday", 3: "Wednesday", 4: "Thursday"
        // 5: "Friday", 6: "Saturday", 7: "Sunday"
        // default: "Invalid day"
        int dayNumber = 3;
        // Your code here:
        String namaHari;
        switch (dayNumber) {
            case 1:
                namaHari="Monday";
                break;
            case 2:
                namaHari="Tuesday";
                break;
            case 3:
                namaHari="Wednesday";
                break;
            case 4:
                namaHari="Thursday";
                break;
            case 5:
                namaHari="Friday";
                break;
            case 6:
                namaHari="Saturday";
                break;
            case 7:
                namaHari="Sunday";
                break;
            default:
                namaHari="Invalid";
        }
        System.out.println("Today is " + namaHari);


        // TODO 2: Grade to GPA
        // Write a switch statement for letter grades:
        // 'A': "4.0 GPA", 'B': "3.0 GPA", 'C': "2.0 GPA"
        // 'D': "1.0 GPA", 'F': "0.0 GPA"
        // default: "Invalid grade"
        char letterGrade = 'B';
        // Your code here:
        String IPK;
        switch (letterGrade) {
            case 'A':
                IPK = "4.0 GPA";
                break;
            case 'B':
                IPK = "3.0 GPA";
                break;
            case 'C':
                IPK = "2.0 GPA";
                break;
            case 'D':
                IPK = "1.0 GPA";
                break;
            case 'F':
                IPK = "0.0 GPA";
                break;
            default:
                IPK = "Invalid grade";
        }
        System.out.println("You have GPA is: " + IPK);


        // TODO 3: Month Days
        // Write a switch statement for months (1-12) showing number of days:
        // 1,3,5,7,8,10,12: "31 days"
        // 4,6,9,11: "30 days"
        // 2: "28 or 29 days"
        // default: "Invalid month"
        int month = 4;
        // Your code here:
        String bulan;
        switch (month){
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                bulan ="31 days";
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                bulan ="30 days";
                break;
            case 2:
                bulan ="28 or 29 days";
                break;
            default:
                bulan ="Invalid month";
                break;
        }
        System.out.println("This month has " + bulan);


        // TODO 4: Traffic Light Action
        // Write a switch statement for traffic light colors:
        // "red": "Stop and wait"
        // "yellow": "Prepare to stop"
        // "green": "Go safely"
        // default: "Invalid signal"
        String trafficLight = "yellow";
        // Your code here:
        String lightColors;
        switch (trafficLight) {
            case "red":
                lightColors="Stop and wait";
                break;
            case "yellow":
                lightColors="Prepare to stop";
                break;
            case "green":
                lightColors="Go safely";
                break;
            default:
                lightColors="Invalid signal";
                break;
        }
        System.out.println(lightColors);


        // TODO 5: Calculator Operations
        // Write a switch statement for basic math operations:
        // '+': "Addition operation"
        // '-': "Subtraction operation"
        // '*': "Multiplication operation"
        // '/': "Division operation"
        // default: "Unknown operation"
        char operation = '*';
        // Your code here:
        String operator;
        switch (operation) {
            case '+':
                operator="Addition operation";
                break;
            case'-':
                operator="Subtraction operation";
                break;
            case'*':
                operator="Multiplication operation";
                break;
            case'/':
                operator="Divison operation";
                break;
            default:
                operator="Unknown operation";
                break;
        }
        System.out.println(operator);


        // TODO 6: Season by Month
        // Write a switch statement grouping months into seasons:
        // 12,1,2: "Winter"
        // 3,4,5: "Spring"
        // 6,7,8: "Summer"
        // 9,10,11: "Fall"
        // default: "Invalid month"
        int seasonMonth = 7;
        // Your code here:
        String months;
        switch (seasonMonth){
            case 12:
            case 1:
            case 2:
                months="Winter";
                break;
            case 3:
            case 4:
            case 5:
                months="Spring";
                break;
            case 6:
            case 7:
            case 8:
                months="Summer";
                break;
            case 9:
            case 10:
            case 11:
                months="Fall";
                break;
            default:
                months="Invalid month";
                break;
        }
        System.out.println("This season is " + months);


        // TODO 7: Exam Grade Range
        // Write a switch statement for score ranges (use score/10):
        // 10,9: "Excellent"
        // 8: "Very good"
        // 7: "Good"
        // 6: "Satisfactory"
        // default: "Needs improvement"
        int examScore = 85; // Hint: use examScore/10 in switch
        // Your code here:
        String grade;
        switch (examScore/10) {
            case 10:
            case 9:
                grade="Excellent";
                break;
            case 8:
                grade="Very good";
            case 7:
                grade="Good";
                break;
            case 6:
                grade="Satisfactory";
                break;
            default:
                grade="Needs improvement";
        }
        System.out.println(grade);


        // TODO 8: Browser Type
        // Write a switch statement for browser names:
        // "chrome": "Google Chrome browser"
        // "firefox": "Mozilla Firefox browser"
        // "safari": "Apple Safari browser"
        // "edge": "Microsoft Edge browser"
        // default: "Unknown browser"
        String browser = "chrome";
        // Your code here:
        String brwsr;
        switch (browser) {
            case "chrome":
                brwsr="Google Chrome browser";
                break;
            case "firefox":
                brwsr="Mozilla Firefox browser";
                break;
            case "safari":
                brwsr="Apple Safari browser";
                break;
            case "edge":
                brwsr="Microsoft Edge browser";
                break;
            default:
                brwsr="Unknown browser";
        }
        System.out.println(brwsr);


        // TODO 9: Priority Level
        // Write a switch statement for priority numbers:
        // 1: "Critical priority"
        // 2: "High priority"
        // 3: "Medium priority"
        // 4: "Low priority"
        // default: "Invalid priority"
        int priority = 2;
        // Your code here:
        String prt;
        switch (priority) {
            case 1:
                prt="Critical priority";
                break;
            case 2:
                prt="High priority";
                break;
            case 3:
                prt="Medium priority";
                break;
            case 4:
                prt="Low priority";
                break;
            default:
                prt="Invalid priority";
        }
        System.out.println(prt);


        // TODO 10: File Extension
        // Write a switch statement for file extensions:
        // "jpg", "png", "gif": "Image file"
        // "mp4", "avi", "mkv": "Video file"
        // "txt", "doc", "pdf": "Document file"
        // default: "Unknown file type"
        String fileExtension = "png";
        // Your code here:
        String file;
        switch(fileExtension) {
            case "jpg":
            case "png":
            case "gif":
                file="Image file";
                break;
            case "mp4":
            case "avi":
            case "mkv":
                file="Video file";
                break;
            case "txt":
            case "doc":
            case "pdf":
                file="Document file";
                break;
            default:
                file="Unknown file type";
                break;
        }
        System.out.println(file);

    }
}

/**
 * SYNTAX REMINDER:
 * ===============
 * switch (variable) {
 *     case value1:
 *         // code for value1
 *         break;
 *     case value2:
 *         // code for value2
 *         break;
 *     default:
 *         // code for default case
 * }
 *
 * KEY POINTS:
 * - Use break; to prevent fall-through
 * - default case is optional but recommended
 * - Switch works with: int, char, String, enum
 * - Multiple cases can share the same code block
 * - Cases must be constant values (not variables)
 */
