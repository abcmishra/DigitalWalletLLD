import java.util.List;

interface TransactionRepository {
    void save(Transaction txn);
    List<Transaction> findByWalletId(String walletId);
}
