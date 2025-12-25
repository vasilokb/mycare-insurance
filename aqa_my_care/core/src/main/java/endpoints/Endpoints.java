package endpoints;

public enum Endpoints {

    DEV_URL_START_PAGE("http://172.17.1.36/insurance/flat");

    private final String value;

    Endpoints(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}