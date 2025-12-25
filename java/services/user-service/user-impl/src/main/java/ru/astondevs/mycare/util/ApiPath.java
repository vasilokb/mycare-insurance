package ru.astondevs.mycare.util;

public interface ApiPath {

  String API_V1 = "/api/v1";
  String USER_SERVICE_BASE = API_V1 + "/user-service";
  String USERS = "/users";
  String USERS_BY_ID = "/users/{userId}";
  String PASSPORT_UPDATES = "/individuals-passport-updates";

}
