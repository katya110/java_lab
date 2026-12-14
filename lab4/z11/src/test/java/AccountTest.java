import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccountTest {

    @Test
    public void shouldRetainStateAndThrowDetailedExceptionWhenWithdrawalFails() {
        Account account = new Account(100);

        InsufficientFundsException exception = assertThrows(
            InsufficientFundsException.class,
            () -> account.withdraw(150)
        );

        assertTrue(exception.getMessage().contains("Запрошено: 150"));
        assertEquals(150, exception.getRequested());
        assertEquals(100, exception.getAvailable());
        assertEquals(100, account.getBalance());
    }
}
