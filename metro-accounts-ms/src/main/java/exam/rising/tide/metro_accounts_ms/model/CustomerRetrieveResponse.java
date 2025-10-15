package exam.rising.tide.metro_accounts_ms.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerRetrieveResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Long customerNumber;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String customerName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String customerMobile;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String customerEmail;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String address1;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String address2;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<SavingsAccountResponse> savings;

    private int transactionStatusCode;

    private String transactionStatusDescription;
}
