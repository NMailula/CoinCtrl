package repository;

//
import java.sql.*;
import java.util.ArrayList;

//
import model.*;

//  Income class - interacts with the application's database
public class IncomeRepository {

    private DBConnection incomeConnection = new DBConnection();


    // Method to save income data into database
    public boolean saveIncome(Income income) {

        // SQL query to insert income data into DB
        String saveIncome = "INSERT INTO income (Income_Source, Expected_Amount, Actual_Amount, Difference, income_date) VALUES (?, ?, ?, ?, ?)";


        //
        try(Connection conn = incomeConnection.getConnection();
        PreparedStatement preparedStatement = conn.prepareStatement(saveIncome)){

            /*

            */

            //
            preparedStatement.setString(1,income.getIncomeTitle());
            //
            preparedStatement.setDouble(2,income.getExpectedAmount());
            //
            preparedStatement.setDouble(3, income.getActualAmount());
            //
            preparedStatement.setDouble(4, income.getDifference());
            //
            preparedStatement.setDate(5, java.sql.Date.valueOf(income.getIncomeDate()));

            int income_rows = preparedStatement.executeUpdate();

            return income_rows > 0;





        }
        //
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }

    // Importing income data from database
    public void ImportIncomeData() throws SQLException {

        //SQL query to select all data from Income table
        String incomeDataImport = "SELECT * FROM income";

        // Income Object as an Array
       ArrayList<Income> incomeList = new ArrayList<>();

        try(Connection conn = incomeConnection.getConnection();
        PreparedStatement prdStmt = conn.prepareStatement(incomeDataImport);
        ResultSet rs = prdStmt.executeQuery();){

            String IncomeTitle = rs.getString("Income_Title");
            Double ExpectedAmount = rs.getDouble("Expected_amount");
            Double ActualAmount = rs.getDouble("Actual_amount");
            Double Difference = rs.getDouble("Difference");
            Date IncomeDate = rs.getDate("Income_date");


            Income  income = new Income();
            income.setIncomeTitle(IncomeTitle);
            income.setExpectedAmount(ExpectedAmount);
            income.setActualAmount(ActualAmount);
            income.setDifference(Difference);


        }



    }

    //
   //  public boolean ImportMonthData(){}







}
