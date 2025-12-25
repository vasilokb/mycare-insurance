package db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DataFromSQL {

    private static Connection connection = DataBaseConnection.getInstance().getConnection();

    public static String getDataAsString(String query, Object... params) {
        StringBuilder queryResult = new StringBuilder();
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            setParameters(statement, params);
            if (query.trim().toLowerCase().startsWith("select")) {
                try (ResultSet result = statement.executeQuery()) {
                    int columnCount = result.getMetaData().getColumnCount();
                    while (result.next()) {
                        for (int i = 1; i <= columnCount; i++) {
                            queryResult.append(result.getString(i)).append("\t");
                        }
                        queryResult.append(System.lineSeparator());
                    }
                }
            } else {
                queryResult.append(statement.executeUpdate());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return queryResult.toString().trim();
    }

    public static List<String> getDataAsList(String query) {
        ResultSet result;
        List<String> queryResult = new ArrayList<>();
        try (Statement statement = connection.createStatement()) {
            result = statement.executeQuery(query);
            int columCount = result.getMetaData().getColumnCount();
            while (result.next()) {
                StringBuilder row = new StringBuilder();
                for (int i = 1; i <= columCount; i++) {
                    row.append(result.getString(i));
                    if (i < columCount) {
                        row.append("\t");
                    }
                }
                queryResult.add(row.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return queryResult;
    }

    private static void setParameters(PreparedStatement statement, Object... params) throws SQLException {
        for (int i = 0; i < params.length; i++) {
            statement.setObject(i + 1, params[i]);
        }
    }
}
