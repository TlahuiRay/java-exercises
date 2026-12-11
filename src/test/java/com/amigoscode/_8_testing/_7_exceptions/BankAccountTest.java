package com.amigoscode._8_testing._7_exceptions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Exercise: Testing Exceptions with BankAccount
 *
 * Practice testing both successful operations and exception scenarios
 * using AssertJ's assertThatThrownBy for fluent exception testing.
 */
@DisplayName("Bank Account Tests")
class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount("ACC-001", 100.0);
    }

    // TODO: 1 - Test that deposit increases the balance.
    //  Deposit 50.0 into the account.
    //  Assert that getBalance() returns 150.0.
    //  Use assertThat(account.getBalance()).isEqualTo(150.0);

    @Test
    @DisplayName("Test that deposit increases the balance")
    void testDepositIncreasesBalance() {
        account.deposit(50.0);
        assertThat(account.getBalance()).isEqualTo(150.0);
    }


    // TODO: 2 - Test that withdraw decreases the balance.
    //  Withdraw 30.0 from the account.
    //  Assert that getBalance() returns 70.0.
    @Test
    @DisplayName("Test that withdraw decreases the balance")
    void testWithdrawDecreasesBalance() {
        account.withdraw(30.0);
        assertThat(account.getBalance()).isEqualTo(70.0);
    }


    // TODO: 3 - Test that withdrawing more than the balance throws InsufficientFundsException.
    //  Use assertThatThrownBy(() -> account.withdraw(200.0))
    //      .isInstanceOf(InsufficientFundsException.class);

    @Test
    @DisplayName("Test that withdrawing more than the balance throws InsufficientFundsException")
    void testWithdrawMoreThanTheBalance() {
        assertThatThrownBy(
                () -> account.withdraw(999.9)).isInstanceOf(InsufficientFundsException.class);
    }


    // TODO: 4 - Test that depositing a negative amount throws IllegalArgumentException.
    //  Use assertThatThrownBy(() -> account.deposit(-50.0))
    //      .isInstanceOf(IllegalArgumentException.class)
    //      .hasMessageContaining("positive");

    @Test
    @DisplayName("Test that depositing a negative amount throws IllegalArgumentException")
    void testDepositNegativeAmount() {
        assertThatThrownBy(() -> account.deposit(-1)).isInstanceOf(IllegalArgumentException.class);
    }


    // TODO: 5 - Test transfer between two accounts.
    //  Create a second BankAccount ("ACC-002", 50.0).
    //  Transfer 40.0 from account to the second account.
    //  Assert account balance is 60.0 and second account balance is 90.0.

    @Test
    @DisplayName("Test transfer between two accounts")
    void testTransferBetweenTwoAccounts() {
        BankAccount secondAccount = new BankAccount("ACC-002", 50.0);
        account.transfer(secondAccount, 40.0);
        assertThat(secondAccount.getBalance()).isEqualTo(90.0);
        assertThat(account.getBalance()).isEqualTo(60.0);

    }


    // TODO: 6 - Verify exception message content for insufficient funds.
    //  Use assertThatThrownBy(() -> account.withdraw(500.0))
    //      .hasMessageContaining("Insufficient funds")
    //      .hasMessageContaining("500");

    @Test
    @DisplayName("Verify exception message content for insufficient funds")
    void testInsufficientFundsMessage() {
        assertThatThrownBy(() -> account.withdraw(500.0))
              .hasMessageContaining("Insufficient funds")
              .hasMessageContaining("500");
    }


    // TODO: 7 - Verify exception type for multiple error scenarios.
    //  Test that withdraw(0) throws IllegalArgumentException.
    //  Test that withdraw(-10) throws IllegalArgumentException.
    //  Test that deposit(0) throws IllegalArgumentException.
    //  Test that transfer to null account throws IllegalArgumentException.
    @Test
    @DisplayName("Test IllegalArgumentException")
    void testIllegalArgumentException() {
        BankAccount secondAccount = new BankAccount("ACC-002", 50.0);
        assertThatThrownBy(() -> account.withdraw(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> account.withdraw(-10)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> account.deposit(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> account.transfer(null, 50.0)).isInstanceOf(IllegalArgumentException.class);

    }
}
