package ir.app.tadabor.data.Paymnet;

public class StartPayment
{
    private String orderId;
    private Double amount;
    private String description;
    private String gatewayId;

    public StartPayment(String orderId, Double amount, String description, String gatewayId) {
        this.orderId = orderId;
        this.amount = amount;
        this.description = description;
        this.gatewayId = gatewayId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getGatewayId() {
        return gatewayId;
    }

    public void setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
    }
}
