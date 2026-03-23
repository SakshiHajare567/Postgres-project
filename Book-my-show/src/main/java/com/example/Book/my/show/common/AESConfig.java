//package com.example.Book.my.show.common;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//@Component
//public class AESConfig {
//    @Value("${aes.secret-key}")
//    private String secretKey;
//
//    public String getSecretKey() {
//        return secretKey;
//    }
//}

package com.example.Book.my.show.common;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "aes")
public class AESConfig {

    private String secretKey;

    public String getSecretKey() {
        return secretKey;
    }

    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }
}
