package autoService6.service;

public class AutoRequestBody {
    public double cost;
    public String startDate;
    public String endDate;
    public String paymentFrequency;
    public double paymentSum;

    public AutoRequestBody() {}

    public AutoRequestBody(double cost, String startDate, String endDate, String paymentFrequency, double paymentSum) {
        this.cost = cost;
        this.startDate = startDate;
        this.endDate = endDate;
        this.paymentFrequency = paymentFrequency;
        this.paymentSum = paymentSum;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getPaymentFrequency() {
        return paymentFrequency;
    }

    public void setPaymentFrequency(String paymentFrequency) {
        this.paymentFrequency = paymentFrequency;
    }

    public double getPaymentSum() {
        return paymentSum;
    }

    public void setPaymentSum(double paymentSum) {
        this.paymentSum = paymentSum;
    }
}