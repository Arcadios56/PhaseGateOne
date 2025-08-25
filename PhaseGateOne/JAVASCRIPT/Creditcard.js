function validateCardNumber(cardNumber) {
    if (!cardNumber || cardNumber.length < 13 || cardNumber.length > 16) {
        return false;
    }

    let sumDigits = 0;
    let isEven = false;

    for (let i = cardNumber.length - 1; i >= 0; i--) {
        let digit = parseInt(cardNumber[i]);
        if (isEven) {
            digit *= 2;
            if (digit > 9) {
                digit -= 9;
            }
        }
        sumDigits += digit;
        isEven = !isEven;
    }

    return sumDigits % 10 === 0;
}

function getCardType(cardNumber) {
    if (!cardNumber || cardNumber.length === 0) {
        return "Unknown card Type";
    }

    const firstDigit = cardNumber[0];
    if (firstDigit === '4') {
        return "Visa";
    } else if (firstDigit === '5') {
        return "MasterCard";
    } else if (firstDigit === '6') {
        return "Discover";
    } else if (cardNumber.startsWith("37")) {
        return "American Express";
    } else {
        return "Unknown CardType";
}
}

function main() {
    const cardNumber = prompt("Enter credit card number: ");
    const isValid = validateCardNumber(cardNumber);
    const cardType = getCardType(cardNumber);

    console.log(cardType);
    if (isValid) {
        console.log(`Credit card type: ${cardType}`);
        console.log("Credit card is valid");
    } else {
        console.log("Credit card is invalid");
}

}


const test = "43576018402626"
console.log(validateCardNumber(test))