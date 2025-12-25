package api.utils;

import com.google.gson.Gson;
import org.joda.time.LocalDate;

import java.util.HashMap;
import java.util.Map;

public class AviationInsuranceFactory {

    private static Map<String, Object> createBaseInsuranceRequest() {

        Map<String, Object> request = new HashMap<>();
        LocalDate currentData = LocalDate.now();

        // travelInsurance
        Map<String, Object> travelInsurance = new HashMap<>();
        travelInsurance.put("individualId", "463df2c1-2869-4e0b-9b90-84911db39cfe");
        travelInsurance.put("insuranceStatus", "PENDING");
        travelInsurance.put("startDate", currentData.plusDays(2).toString("dd-MM-yyyy"));
        travelInsurance.put("endDate", currentData.plusMonths(3).toString("dd-MM-yyyy"));
        travelInsurance.put("sumInsured", 66666);
        travelInsurance.put("cost", 6666);
        travelInsurance.put("instalment", "ONE");
        request.put("travelInsurance", travelInsurance);

        // aviationProgram
        Map<String, Object> aviationProgram = new HashMap<>();
        aviationProgram.put("aircraftType", "SLA");
        aviationProgram.put("flightPurpose", "AON");
        aviationProgram.put("amountCivilLiability", 666666);
        aviationProgram.put("pilotQualification", true);
        request.put("aviationProgram", aviationProgram);

        // aircraft
        Map<String, Object> aircraft = new HashMap<>();
        aircraft.put("operatorName", "Харисов Игнат Анатольевич");
        aircraft.put("registrationNumber", "KO-1K3IF");
        aircraft.put("certificateNumber", "CA900");
        aircraft.put("certificateValidity", "12-11-2024");
        request.put("aircraft", aircraft);

        // peopleOnBoard
        Map<String, Object> peopleOnBoard = new HashMap<>();
        peopleOnBoard.put("crewCount", 4);
        peopleOnBoard.put("amountOneCrew", 6666666);
        peopleOnBoard.put("passengersCount", 666);
        peopleOnBoard.put("amountOnePass", 6666666);
        peopleOnBoard.put("personalItems", false);
        peopleOnBoard.put("medicalExpenses", false);
        request.put("peopleOnBoard", peopleOnBoard);
        return request;
    }

    public static String createValidInsuranceRequest() {
        return new Gson().toJson(createBaseInsuranceRequest());
    }

    public static String createInvalidInsuranceRequest() {
        Map<String, Object> request = createBaseInsuranceRequest();
        Map<String, Object> travelInsurance = (Map<String, Object>) request.get("travelInsurance");
        travelInsurance.put("individualId", "INVALID_INDIVIDUAL_ID");
        return new Gson().toJson(request);
    }

    // билд тела запроса без страховой суммы
    public static String createInvalidInsuranceRequestWithoutSumInsurance() {
        Map<String, Object> request = createBaseInsuranceRequest();
        Map<String, Object> travelInsurance = (Map<String, Object>) request.get("travelInsurance");
        travelInsurance.put("sumInsured", "");
        return new Gson().toJson(request);
    }

    //билд тела запроса без имени пилота
    public static String createInvalidInsuranceRequestWithoutOperatorName() {
        Map<String, Object> request = createBaseInsuranceRequest();
        Map<String, Object> travelInsurance = (Map<String, Object>) request.get("aircraft");
        travelInsurance.put("operatorName", "");
        return new Gson().toJson(request);
    }

    //билд тела запроса без регистрационного номера самолета
    public static String createInvalidInsuranceRequestWithoutRegistrationNumber() {
        Map<String, Object> request = createBaseInsuranceRequest();
        Map<String, Object> travelInsurance = (Map<String, Object>) request.get("aircraft");
        travelInsurance.put("registrationNumber", "");
        return new Gson().toJson(request);
    }
}