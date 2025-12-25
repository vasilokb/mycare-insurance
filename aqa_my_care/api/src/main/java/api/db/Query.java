package api.db;


import db.DataBaseConnection;
import io.qameta.allure.Step;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;

public class Query {

    public static String simpleSelectQuery(String selectWhat, String fromWhere, String whereWhat, String equalsToWhat) {
        String data = null;
//        try (Statement stmt = getInstance(DEV_DB, "mycruser", "mycrpasswd").getConnection().createStatement();
//             ResultSet rs = stmt.executeQuery("SELECT " + selectWhat + " FROM " + fromWhere +
//                     " WHERE " + whereWhat + " = '" + equalsToWhat + "';")) {
//
//            while (rs.next()) {
//                data = rs.getString(selectWhat);
//            }
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
        return data;
    }

    public static HashMap<String, Object> getAuthorityDocByIndividualId(String individualId) {
        HashMap<String, Object> authorityDoc = new HashMap<>();
//        try (Statement stmt = getInstance(BASE_URI_TEST, "mycruser", "mycrpasswd").getConnection().createStatement();
//             ResultSet rs = stmt.executeQuery("SELECT * FROM authority WHERE individual_id = '" + individualId + "';")) {
//
//            while (rs.next()) {
//                authorityDoc.put("individual_Id", rs.getString("individual_Id"));
//                authorityDoc.put("position", rs.getString("position"));
//                authorityDoc.put("type", rs.getString("type"));
//                authorityDoc.put("start_date", rs.getString("start_date"));
//                authorityDoc.put("expiration_date", rs.getString("expiration_date"));
//                authorityDoc.put("number", rs.getString("number"));
//            }
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
        return authorityDoc;
    }

    /// *реализация отложена до настройки конфигов*
//    public static Set<String> getCountOfRecordInDB(String individualId, String phoneNumber) {
//        // String query = "select count(p.phone) quantity from phone p where p.individual_id = '%s' and p.phone = '%s'".formatted(individualId, phoneNumber);
//        // System.out.println(query);
//        Set<String> phoneNumbers = new HashSet<>();
//
//        try (Statement stmt = getInstance(BASE_URI_DEV, "mycruser", "mycrpasswd").getConnection().createStatement()) {
//            // ResultSet rs = stmt.executeQuery("SELECT count(*) FROM phone p WHERE p.individual_id = '%s' and p.phone = '%s'".formatted(individualId, phoneNumber));
//            ResultSet rs = stmt.executeQuery("SELECT phone FROM phone p WHERE p.individual_id = '%s' and p.phone = '%s'".formatted(individualId, phoneNumber));
//
//            while (rs.next()) {
//                phoneNumbers.add(rs.getString("phone"));
//            }
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
//        return phoneNumbers;
//    }

    //todo  селект для примера. Все, что закомменчено выше нужно исправить под такой формат
    @Step("Получение названия страны")
    public static String getCountry(String city) {
        String sql = "SELECT c.country FROM city c where c.name = ?";
        String country = null;

        try (Connection connection = DataBaseConnection.getInstance().getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, city);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    country = rs.getString("country");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return country;
    }

}

