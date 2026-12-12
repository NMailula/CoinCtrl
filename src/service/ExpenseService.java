package service;


import model.*;
import repository.*;

import java.time.LocalDate;

// Expense data related service (Interacts with main back end application and repository)
public class ExpenseService {

    //
    static ExpenseRepository repo = new ExpenseRepository();
    static Expense expense = new Expense();


    // Processing Expense Data to Expense Repository
    public void ExpenseDataProcessing(String ExpenseTitle, double ExpenseAmount, String ExpenseType, LocalDate ExpenseDate){

        //
        if (ExpenseTitle.matches("[a-zA-Z]+ ") || ExpenseAmount > 0) {

            //
            expense.setExpenseTitle(ExpenseTitle);
            expense.setExpenseType(ExpenseType);
            //
            expense.setExpenseDate(ExpenseDate);
            expense.setExpenseAmount(ExpenseAmount);

        } else {
            System.out.println("Error: Invalid Input");
        }

        //
        boolean saved = repo.saveExpense(expense);
        System.out.println(saved ? "Expense Saved" : "Expense Not Saved");




    }



}
