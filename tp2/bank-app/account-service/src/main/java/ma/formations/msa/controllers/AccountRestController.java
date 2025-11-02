package ma.formations.msa.controllers;

import ma.formations.msa.clients.CustomerRestClient;
import ma.formations.msa.entities.BankAccount;
import ma.formations.msa.entities.Customer;
import ma.formations.msa.repositories.AccountRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AccountRestController {

    private final AccountRepository accountRepository;
    private final CustomerRestClient customerRestClient;

    public AccountRestController(AccountRepository accountRepository,
                                 CustomerRestClient customerRestClient) {
        this.accountRepository = accountRepository;
        this.customerRestClient = customerRestClient;
    }

    // GET /api/accounts/{accountId}
    @GetMapping("/accounts/{accountId}")
    public ResponseEntity<?> getBankAccountById(@PathVariable String accountId){
        BankAccount bankAccount = accountRepository.findById(accountId).orElse(null);
        if (bankAccount == null) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("errorMessage","account not found"));
        }

        // appel Feign -> récup client depuis customer-service
        Customer customer = customerRestClient.getCustomerById(bankAccount.getCustomerId());
        bankAccount.setCustomer(customer);

        return ResponseEntity.ok(bankAccount);
    }

    // GET /api/accounts
    @GetMapping("/accounts")
    public List<BankAccount> accountList(){
        return accountRepository.findAll();
    }
}
