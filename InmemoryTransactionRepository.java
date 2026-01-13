import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

class InMemoryTransactionRepository implements TransactionRepository {

    private final List<Transaction> transactions = new CopyOnWriteArrayList<>();

    @Override
    public void save(Transaction txn) {
        transactions.add(txn);
    }

    @Override
    public List<Transaction> findByWalletId(String walletId) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction txn : transactions) {
            if (walletId.equals(txn.getFromWalletId()) ||
                    walletId.equals(txn.getToWalletId())) {
                result.add(txn);
            }
        }
        return result;
    }
}
