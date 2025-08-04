import java.sql.*;

public class Database {
    // JDBC URL, username, and password of MySQL server
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/javaproject";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "archit712";

    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD)
    public static void main(String[] args) {
        try {
            // Step 1: Register JDBC driver
                // Step 3: Create a statement
                try (Statement statement = connection.createStatement()) {


                         // Step 4: Insert user data
                         String insertUserQuery = "INSERT INTO users (username, password) VALUES (?, ?)";
                         try (PreparedStatement preparedStatement = connection.prepareStatement(insertUserQuery)) {
                             // Replace "your_username" and "your_password" with actual values
                             preparedStatement.setString(1, "your_username");
                             preparedStatement.setString(2, "your_password");
                             preparedStatement.executeUpdate();

                         }
                    
                             

                    // Step 4: Insert ticket data
                    for (Ticket ticket : RailwayManagementSystem.bookedTickets) {
                        if (ticket != null) {
                            String insertTicketQuery = "INSERT INTO tickets (ticket_id, train_name, start_station, destination) "
                                    + "VALUES (?, ?, ?, ?)";
                            try (PreparedStatement preparedStatement = connection.prepareStatement(insertTicketQuery)) {
                                preparedStatement.setInt(1, ticket.getTicketNumber());
                                preparedStatement.setString(2, ticket.getTrainName());
                                preparedStatement.setString(3, ticket.getStartStation());
                                preparedStatement.setString(4, ticket.getDestination());
                                preparedStatement.executeUpdate();
                            }
                        }
                    }

                    // Step 5: Retrieve and display ticket data
                    String selectDataQuery = "SELECT * FROM tickets";
                    try (ResultSet resultSet = statement.executeQuery(selectDataQuery)) {
                        System.out.println("Ticket Database:");
                        System.out.println("-----------------------------------------------------------------");
                        while (resultSet.next()) {
                            int ticketNumber = resultSet.getInt("ticket_number");
                            String trainName = resultSet.getString("train_name");
                            String startStation = resultSet.getString("start_station");
                            String destination = resultSet.getString("destination");

                            System.out.println("Ticket Number: " + ticketNumber);
                            System.out.println("Train Name: " + trainName);
                            System.out.println("Start Station: " + startStation);
                            System.out.println("Destination: " + destination);
                            System.out.println("-----------------------------------------------------------------");
                        }
                    }
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}
