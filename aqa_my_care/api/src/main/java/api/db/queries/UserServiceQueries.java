package api.db.queries;


import api.model.userservice.PassportUpdate;
import db.DataBaseConnection;
import io.qameta.allure.Step;

import java.sql.*;
import java.util.UUID;

public class UserServiceQueries {
    @Step("Получение количества заявок на страхование")
    public static int getUserServiceCount(UUID individualId) {
        String sql = "SELECT COUNT(*) AS count FROM public.phone WHERE individual_id = ?";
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

    @Step("Получение количества заявок на полис ДМС")
    public static int getDmsInsuranceCount(UUID individualId) {
        String sql = "SELECT COUNT(*) AS count FROM dms_service.dms_insurance WHERE individual_id = ?";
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

    @Step("Добавление паспортных данных пользователю")
    public static void createPassportData(PassportUpdate data) {
        String sql_insert = "INSERT into user_service.PASSPORTS (id, series, number, validity_date, department, issue_date) values (?,?,?,?::timestamp,?,?::timestamp)";
        String sql_update = "UPDATE user_service.users set passport_id = ? where id = ?";

        try (Connection connection = DataBaseConnection.getInstance().getConnection();
             PreparedStatement ps_insert = connection.prepareStatement(sql_insert);
             PreparedStatement ps_update = connection.prepareStatement(sql_update)
        ) {
            ps_insert.setObject(1, data.getIndividualId());
            ps_insert.setString(2, data.getPassports().getSeries());
            ps_insert.setString(3, data.getPassports().getNumber());
            ps_insert.setString(4, data.getPassports().getValidityDate());
            ps_insert.setString(5, data.getPassports().getDepartment());
            ps_insert.setString(6, data.getPassports().getIssueDate());
            ps_insert.execute();

            ps_update.setObject(1, data.getIndividualId());
            ps_update.setObject(2, data.getIndividualId());
            ps_update.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args){
//        System.out.println("------------||||||||||||||---------------");
//        String selectQueryList = "select authority_id from authorization_service.authority";
//        List<String> resultAslist = DataFromSQL.getDataAsList(selectQueryList);
//        resultAslist.forEach(System.out::println);
//        System.out.println(resultAslist.size());
//        System.out.println("------------||||||||||||||---------------");
//        String selectQueryList1 = "select * from authorization_service.authority";
//        List<String> resultAslist1 = DataFromSQL.getDataAsList(selectQueryList1);
//        resultAslist1.forEach(System.out::println);
//        System.out.println(resultAslist1.size());

//        String delQueryStringDoc = "delete FROM auto_service.auto_claim_document WHERE claim_id='5ef6b8a5-fa42-4da5-b971-56ecec159c82';";
//        String delQueryStringClime = "delete FROM auto_service.auto_insurance_claim WHERE claim_id='5ef6b8a5-fa42-4da5-b971-56ecec159c82';";
//        String isDocDel = DataFromSQL.getDataAsString(delQueryStringDoc);
//        String isClimeDel = DataFromSQL.getDataAsString(delQueryStringClime);
//        System.out.println("Doc: "+ isDocDel + "\nClime:  "+ isClimeDel);
////        System.out.println("------------||||||||||||||---------------");
////        String selectQueryString = "select * from authorization_service.authority where authority_id = '77e93ed2-c32f-42af-9c43-ecd797c30162'";
////        String resultAsString = DataFromSQL.getDataAsString(selectQueryString);
////        System.out.println(resultAsString);
//        System.out.println("------------||||||||||||||---------------");
    }
}