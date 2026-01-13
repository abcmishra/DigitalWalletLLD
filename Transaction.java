import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class Transaction {
    private final String transactionId;
    private final String fromWalletId;
    private final String toWalletId;
    private final BigDecimal amount;
    private final TransactionType transactionType;
    private TransactionStatus transactionStatus;
    private final Instant createdAt;

    public Transaction(String transactionId,String fromWalletId,String toWalletId,BigDecimal amount,
                       TransactionType transactionType,TransactionStatus transactionStatus,Instant createdAt){
        this.transactionId = UUID.randomUUID().toString();
        this.fromWalletId=fromWalletId;
        this.toWalletId=toWalletId;
        this.amount=amount;
        this.transactionType=transactionType;
        this.transactionStatus=TransactionStatus.PENDING;
        this.createdAt=createdAt;

    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getFromWalletId() {
        return fromWalletId;
    }

    public String getToWalletId() {
        return toWalletId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public TransactionStatus getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(TransactionStatus transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
