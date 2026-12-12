package service;

import model.*;
import repository.*;

// Income Service class
public class IncomeService {

    //
    IncomeRepository IR = new IncomeRepository();
    Income income = new Income();

    // Processing Income Data (Saving data to Income Repository)
    public void IncomeDataProcessing(String incomeTitle, double expectedAmount, double actualAmount) {

        // Syntax to perform simple mathematical function
        double difference = actualAmount - expectedAmount;

        income.setIncomeTitle(incomeTitle);
        income.setExpectedAmount(expectedAmount);
        income.setActualAmount(actualAmount);
        income.setDifference(difference);

        //
        System.out.println("Difference is R" + difference);

        boolean incomeSaved = IR.saveIncome(income);
        System.out.println(incomeSaved ? "Income Saved" : "Income Not Saved");



    }

    // Importing Income data to model and 'front-end'
    public void IncomeToApp(){}

}
