package dms_service.DMSSr_5;

public class PolicyExtensionValidationsTypes {

    public enum RequiredPolicyField {
        COST("cost"),
        START_DATE("startDate"),
        END_DATE("endDate"),
        PAYMENT_FREQUENCY("paymentFrequency"),
        PAYMENT_SUM("paymentSum");

        private final String fieldName;

        RequiredPolicyField(String fieldName) {

            this.fieldName = fieldName;
        }

        public String getFieldName() {

            return fieldName;
        }
    }

    public enum InvalidPolicyField {
        NEGATIVE_COST(-100.0, "cost"),
        ZERO_COST(0.0, "cost"),
        INVALID_DATE_FORMAT("2024/06/19", "startDate"),
        PAST_DATE("01-01-2020", "startDate"),
        END_DATE_BEFORE_START("18-06-2023", "endDate"),
        INVALID_FREQUENCY("WEEKLY", "paymentFrequency"),
        NEGATIVE_PAYMENT(-500.0, "paymentSum"),
        LONG_PAYMENT(11111111, "paymentSum"),
        SHORT_PAYMENT(12, "paymentSum");

        private final Object invalidValue;
        private final String fieldName;

        InvalidPolicyField(Object invalidValue, String fieldName) {
            this.invalidValue = invalidValue;
            this.fieldName = fieldName;
        }

        public Object getInvalidValue() {

            return invalidValue;
        }

        public String getFieldName() {

            return fieldName;
        }
    }
}
