package exam.rising.tide.metro_accounts_ms.service;

import exam.rising.tide.metro_accounts_ms.entity.Customer;
import exam.rising.tide.metro_accounts_ms.entity.SavingsAccount;
import exam.rising.tide.metro_accounts_ms.model.CustomerRequest;
import exam.rising.tide.metro_accounts_ms.model.CustomerResponse;
import exam.rising.tide.metro_accounts_ms.model.CustomerRetrieveResponse;
import exam.rising.tide.metro_accounts_ms.model.SavingsAccountResponse;
import exam.rising.tide.metro_accounts_ms.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    public CustomerResponse createCustomer(CustomerRequest customer){

        Customer newCustomer = Customer
                .builder()
                .customerName(customer.getCustomerName())
                .customerMobile(customer.getCustomerMobile())
                .customerEmail(customer.getCustomerEmail())
                .address1(customer.getAddress1())
                .address2(customer.getAddress2())
                .build();

        Customer result = accountRepository.save(newCustomer);

        return CustomerResponse
                .builder()
                .customerNumber(result.getCustomerNumber())
                .transactionStatusCode(201)
                .transactionStatusDescription("Customer created")
                .build();
    }

    public CustomerRetrieveResponse retrieveCustomer(Long customerNumber){
        CustomerRetrieveResponse result;
        Optional<Customer> customerOpt = accountRepository.findById(customerNumber);
        
        if(customerOpt.isPresent()) {
            Customer customer = customerOpt.get();
            List<SavingsAccount> savingsAccount = customer.getSavings();
            
            result = CustomerRetrieveResponse
                    .builder()
                    .customerNumber(customer.getCustomerNumber())
                    .customerName(customer.getCustomerName())
                    .customerMobile(customer.getCustomerMobile())
                    .customerEmail(customer.getCustomerEmail())
                    .address1(customer.getAddress1())
                    .address2(customer.getAddress2())
                    .savings(savingsAccount.stream().map(account ->
                            SavingsAccountResponse
                                    .builder()
                                    .accountNumber(account.getAccountNumber())
                                    .accountType(account.getAccountType())
                                    .availableBalance(account.getAvailableBalance())
                                    .build())
                            .collect(Collectors.toList()))
                    .transactionStatusCode(302)
                    .transactionStatusDescription("Customer Account Found!")
                    .build();

        }else{
            result = CustomerRetrieveResponse
                    .builder()
                    .transactionStatusCode(404)
                    .transactionStatusDescription("Customer not found")
                    .build();
        }
        return result;
    }
}
