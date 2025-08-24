function menstrual_cycle() {

    console.log("Menstrual Cycle Calculator");
    console.log("Enter the first day of your last period.");
    
   
let year = parseInt(prompt("Year: "));
let month = parseInt(prompt("Within 12 Months (1-12): "));
let day = parseInt(prompt("Within one to thirty-one Days (1-31): "));
    

let cycle_length = parseInt(prompt("Enter your average cycle length (within 28days): "));
    
   
    if (cycle_length < 21 || cycle_length > 35) {
        console.log("Cannot be less than 21 and greater than 35");
        return;
    }
    if (month < 1 || month > 12 || day < 1 || day > 31) {
        console.log("Enter a valid date");
        return;
    }
}