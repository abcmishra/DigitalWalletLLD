import java.math.BigDecimal;

public class Wallet {
    private final String walletId;
    private final String userId;
    private BigDecimal balance;
    private final Currency currency;
    private WalletStatus walletStatus;

    public synchronized void credit(){
        balance= balance.add(amount);

    }
    public synchronized  void debit(BigDecimal amount){
        if(balance.compareTo(amount)<0)
            throw new IllegalArgumentException();
    }
    balance = balance.substract(amount);

}
