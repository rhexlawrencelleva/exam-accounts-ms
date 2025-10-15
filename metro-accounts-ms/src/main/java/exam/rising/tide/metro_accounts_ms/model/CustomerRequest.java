package exam.rising.tide.metro_accounts_ms.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequest {

    private String customerName;
    private String customerMobile;
    private String customerEmail;
    private String address1;
    private String address2;
}
