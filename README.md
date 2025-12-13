# WEB UI test scenarios
### Scenario 1: Login Validation

Steps:
1. Enter invalid login credentials
2. Enter valid login credentials
3. Click Logout

---

### Scenario 2: Money Transfer Between Accounts

Steps:
1. Login
2. Navigate to Account Overview
3. Read account numbers and balances for the first and second users
4. Open Transfer Funds
5. Input transfer amount: $100
6. Set From Account as the first user
7. Set To Account as the second user
8. Click Transfer
9. Navigate back to Account Overview
10. Read balances again and validate the transfer

---

### Scenario 3: Add New Account
Steps:
1. Login
2. Navigate to Open New Account
3. Click Open New Account
4. Receive the bill
5. Navigate to Account Overview
6. Verify the bill appears in the account


# API Test Scenarios
### Scenario 1: Login Validation

Steps:
1. Send GET /login with invalid credentials.
2. Send GET /login with valid credentials.
3. Validate client data and session is received.
4. Send POST /logout.

---

### Scenario 2: Money Transfer Between Accounts

Steps:
1. Login via API and extract customer_id.
2. Send GET to retrieve account list using customer_id.
3. Extract from_account and to_account IDs from the list.
4. Send POST /transfer with extracted IDs and amount $100.
5. Verify transaction confirmation is received.
6. Re-send GET for account list.
7. Validate new account balances reflect the transfer.

---

### Scenario 3: Add New Account
Steps:
1. Login via API and extract customer_id.
2. Send POST /createAccount with customer_id and account type.
3. Verify successful creation and extract new_account_id.
4. Send GET to retrieve the updated account list.
5. Validate new_account_id is present in the list.
```bash
mvn clean verify


