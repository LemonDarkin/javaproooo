Project: Income and Expense

Perared By: Ryskulov Alinur
 
Contents
- Presentation(https://drive.google.com/file/d/1U5ZcVq_qLBiIZaAEE-HiQNW7hUXgJYVx/view)
- Video(https://youtu.be/-nD_Kxj_G2U   ,    https://youtu.be/LTncxaj7JZE) Агай у меня в приложении лимит 10 минут был из за этого 2 видео
- [Description]()


### Presentation Link

Click [here](https://docs.google.com/presentation/d/1F4aJF5y3-fd8UbX_ygyM4bhsx8LkwT2Sm0K5TrfqFmU/edit?usp=sharingЯЦ) to open my presentation.

### Description

This project is about Income and Expense application.

The program is written in Java.

It reads financial transactions from a text file, identifies income and expenses, detects currencies, converts amounts into Kyrgyz soms (KGS), and calculates the final balance.

The program also checks invalid transactions and saves the results into an output file.

### Algorithms

The program uses several basic algorithms:

Reading files — reads financial transactions using Scanner.

String processing — converts text to lowercase and searches for keywords.

Transaction detection — identifies income and expenses.

Currency detection — recognizes USD, EUR, RUB, and KGS.

Amount extraction — finds numbers inside transaction descriptions.

Currency conversion — converts all amounts into KGS.

Calculations — calculates total income, expenses, and balance.

Validation — detects transactions with missing information.

These are some Java methods and commands I learned while creating this project.

Scanner in = new Scanner(inputFile);

Reads information from a text file.

String lower = line.toLowerCase();

Converts text into lowercase letters.

if (lower.contains("salary")) {
    type = "INCOME";
}

Checks whether a transaction contains a specific word.

Character.isDigit(c)

Checks whether a character is a digit.

double kgs = amount * rate;

Converts an amount into Kyrgyz soms.

totalIncome += kgs;
totalOutcome += kgs;

Calculates total income and expenses.

out.println("Balance: " + (totalIncome - totalOutcome));



### Conclusion

## Conclusion

This project demonstrates a simple financial transaction analyzer developed in Java. It reads transaction data from an input file, identifies income and expenses, detects currencies, and converts all amounts into Kyrgyz soms (KGS) using predefined exchange rates.

The program calculates total income, total expenses, and the final balance. It also identifies invalid or incomplete transactions and counts skipped entries. All results are saved to an output file.

Through this project, I practiced working with files, exception handling, loops, conditional statements, strings, and mathematical calculations in Java.

**Overall, this project helped me improve my Java programming skills and understand how to create a basic file-based financial management system.**
