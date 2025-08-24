def main():
    # Welcome message
    print("Menstrual Cycle Calculator")
    print("Enter the first day of your last period.")
    
    year = int(input("Year: "))
    month = int(input("Within 12 Months (1-12): "))
    day = int(input("Within one to thirty-one Days (1-31): "))
    
    cycle_length = int(input("Enter your average cycle length (within 28days): "))
    
    if cycle_length < 21 or cycle_length > 35:
        print("Cannot be less than 21 and greater than 35")
        return
    if month < 1 or month > 12 or day < 1 or day > 31:
        print("Enter a valid date")
        return