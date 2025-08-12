package parkqwik.park.Model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "users")

public class User {
    @Id
    private String id;
    private String phoneNumber;
    private String otp;
    private boolean isVerified;
    private String vehicleNumber;
}
