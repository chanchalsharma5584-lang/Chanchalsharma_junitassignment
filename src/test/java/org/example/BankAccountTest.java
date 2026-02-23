package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class BankAccountTest {
    // 1️⃣ Initial balance set correctly
    @Test
    void initialBalanceSetCorrectly() {
        BankAccount account = new BankAccount(1000);
        assertEquals(1000, account.getBalance(), 0.001);
    }

    // 2️⃣ Deposit increases balance
    @Test
    void depositIncreasesBalance() {
        BankAccount account = new BankAccount(500);
        account.deposit(200);
        assertEquals(700, account.getBalance(), 0.001);
    }

    // 3️⃣ Negative deposit throws exception
    @Test
    void negativeDepositThrowsException() {
        BankAccount account = new BankAccount(500);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-100));
    }

    // 4️⃣ Withdraw decreases balance
    @Test
    void withdrawDecreasesBalance() {
        BankAccount account = new BankAccount(500);
        account.withdraw(200);
        assertEquals(300, account.getBalance(), 0.001);
    }

    // 5️⃣ Withdraw more than balance throws exception
    @Test
    void withdrawMoreThanBalanceThrowsException() {
        BankAccount account = new BankAccount(300);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(500));
    }

}