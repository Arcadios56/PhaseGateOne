import java.util.Scanner;
public class Creditcard{
public static void main(String[] args){

	Scanner scanner = new Scanner(System.in);
System.out.print("Enter credit card number: ");
String cardNumber = scanner.nextLine();


boolean isValid = validateCardNumber(cardNumber);
String cardType = getCardType(cardNumber);
System.out.println(cardType);

	if(isValid) {
	System.out.print("Credit card type: " + cardType);
	System.out.print("Credit card is valid");
} else {
System.out.print("Credit card is invalid");
}
}

public static boolean validateCardNumber(String cardNumber) {
	if (cardNumber == null ||  cardNumber.length() <13 || cardNumber.length() > 16) {
	return false;
}

	int sum = 0;
boolean isEven = false;

for (int index = cardNumber.length() -1; index >= 0; index--){
int digit = cardNumber.charAt(index) - '0';

if(isEven){
digit *= 2;

if (digit > 9) {
digit -=9;
}
}
	sum+= digit;
	isEven = !isEven;
}
return sum % 10 == 0;
}
public static String getCardType(String cardNumber) {
if (cardNumber == null || cardNumber.isEmpty()) {
	return "Unknown card Type";
}

char firstDigit = cardNumber.charAt(0);
if(firstDigit == '4') {
	return "visa";}

else if(firstDigit == '5') {
	return "MasterCard";}

else if(firstDigit == '6') {
	return "Discover";}

else if (cardNumber.startsWith("37")) {
        return "American Express";

}else {
return "Unknown CardType";
}
}
}







