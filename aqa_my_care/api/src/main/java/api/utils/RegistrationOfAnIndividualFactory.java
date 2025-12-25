package api.utils;

import com.google.gson.Gson;
import org.apache.commons.lang3.RandomStringUtils;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class RegistrationOfAnIndividualFactory {

    private static final Random random = new Random();

    private static Map<String, Object> createRegistrationOfAnIndividualBody() {
        Map<String, Object> request = new HashMap<>();
        request.put("email", "aidoutlast@gmail.com");
        request.put("password", "DeadNumber1133!");
        request.put("firstName", "Александр");
        request.put("lastName", "Меньшиков");
        request.put("middleName", "Михайлович");
        request.put("phone", "+79196774532");
        request.put("birthDate", "1992-10-02");
        request.put("gender", "MALE");
        return request;
    }

    private static Map<String, Object> createRegistrationOfAnIndividualRandomBody() {
        Map<String, Object> request = new HashMap<>();
        request.put("email", "user" + generatePhoneNumberAndEmail(900000000) + "@gmail.com");
        request.put("password", "Pass" + random.nextInt(1000) + "!");
        request.put("firstName", generateRandomName(10));
        request.put("lastName", generateRandomName(10));
        request.put("middleName", generateRandomName(10));
        request.put("phone", "+79" + generatePhoneNumberAndEmail(900000000));
        request.put("birthDate", generateRandomBirthDate());
        request.put("gender", random.nextBoolean() ? "MALE" : "FEMALE");
        return request;
    }

    private static String generateRandomBirthDate() {
        long minDay = LocalDate.of(1950, 1, 1).toEpochDay();
        long maxDay = LocalDate.of(2005, 1, 1).toEpochDay();
        long randomDay = ThreadLocalRandom.current().nextLong(minDay, maxDay);
        return LocalDate.ofEpochDay(randomDay).toString();
    }

    private static String generateRandomName(int length) {
        return RandomStringUtils.randomAlphabetic(length);
    }

    private static int generatePhoneNumberAndEmail(int length) {
        return random.nextInt(length);
    }

    public static String createResponseRandomBody() {
        return new Gson().toJson(createRegistrationOfAnIndividualRandomBody());
    }

    public static String createResponseRepeatData() {
        return new Gson().toJson(createRegistrationOfAnIndividualBody());
    }

    public static String invalidResponse() {
        Map<String, Object> request = createRegistrationOfAnIndividualBody();
        request.put("birthDate", "");
        System.out.println(request);
        return new Gson().toJson(request);
    }
}
