package jdbc_task;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Mysql {
    public static void main(String[] args) {
            String query = "select * from employees1 ";


        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employeedetails2?" +
                "user=root & password=Thanda@1525")) {

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()){
                System.out.println(resultSet.getInt(1) +" " + resultSet.getString(2));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
