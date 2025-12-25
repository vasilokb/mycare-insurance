package api.db.queries;

import db.DataBaseConnection;
import io.qameta.allure.Step;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class PropServiceQueries {
    @Step("Получение количества заявок на полис СН")
    public static int getPropertyClaimsCount(UUID individualId) {
        String sql = "SELECT COUNT(*) AS count FROM property_service.property_insurance where individual_id = ?";
        int count = 0;

        try (Connection connection = DataBaseConnection.getInstance().getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, individualId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    count = rs.getInt("count");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }
}
