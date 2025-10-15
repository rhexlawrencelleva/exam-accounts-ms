package exam.rising.tide.metro_accounts_ms.controller;

import exam.rising.tide.metro_accounts_ms.model.CustomerRequest;
import exam.rising.tide.metro_accounts_ms.model.CustomerResponse;
import exam.rising.tide.metro_accounts_ms.model.CustomerRetrieveResponse;
import exam.rising.tide.metro_accounts_ms.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping(value = "/account",
            produces = MediaType.APPLICATION_JSON_UTF8_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CustomerResponse> customerCreation(@RequestBody CustomerRequest customer){
        return ResponseEntity.ok(accountService.createCustomer(customer));
    }

    @GetMapping(value = "/account/{customerNumber}",
            produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public ResponseEntity<CustomerRetrieveResponse> customerRetrieval(@PathVariable Long customerNumber){
        return ResponseEntity.ok(accountService.retrieveCustomer(customerNumber));
    }
}
