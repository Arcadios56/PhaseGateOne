import java.util.Scanner;

public class MenstrualCycle{
public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        

System.out.println("Menstrual Cycle Calculator");
System.out.println("Enter the first day of your last period.");
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Within 12 Months (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Within one to thirty-one Days (1-31): ");
        int day = scanner.nextInt();
        
        
System.out.print("Enter your average cycle length (within 28days): ");
        int cycleLength = scanner.nextInt();
        
       
        if (cycleLength < 21 || cycleLength > 35) {
            System.out.println("Cannot be less than 21 and greater than 35");
}
        if (month < 1 || month > 12 || day < 1 || day > 31) {
            System.out.println("Enter a valid date");
           
            return;
}
}
}

