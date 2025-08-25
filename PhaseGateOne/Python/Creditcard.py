def validate_card_number(card_number):
    if card_number is None or len(card_number) < 13 or len(card_number) > 16:
        return False
    
    sum_digits = 0
    is_even = False
    
    for digit in reversed(card_number):
        digit = int(digit)
        if is_even:
            digit *= 2
            if digit > 9:
                digit -= 9
        sum_digits += digit
        is_even = not is_even
    
    return sum_digits % 10 == 0

def get_card_type(card_number):
    if card_number is None or len(card_number) == 0:
        return "Unknown card Type"
    
    first_digit = card_number[0]
    if first_digit == '4':
        return "Visa"
    elif first_digit == '5':
        return "MasterCard"
    elif first_digit == '6':
        return "Discover"
    elif card_number.startswith("37"):
        return "American Express"
    else:
        return "Unknown CardType"

def main():
    card_number = input("Enter credit card number: ")
    is_valid = validate_card_number(card_number)
    card_type = get_card_type(card_number)
    
    print(card_type)
    if is_valid:
        print(f"Credit card type: {card_type}")
        print("Credit card is valid")
    else:
        print("Credit card is invalid")
    print(get_card_type(card_number))

if __name__ == "__main__":
	main()
  


