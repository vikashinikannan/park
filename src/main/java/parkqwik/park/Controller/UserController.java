package parkqwik.park.Controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import parkqwik.park.Service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/send-otp")
    public String sendOtp(@RequestParam String phoneNumber) {
        return "OTP Sent: " + userService.sendOtp(phoneNumber);
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String phoneNumber, @RequestParam String otp) {
        return userService.verifyOtp(phoneNumber, otp) ? "OTP Verified" : "Invalid OTP";
    }

    @PostMapping("/add-vehicle")
    public String addVehicle(@RequestParam String phoneNumber, @RequestParam String vehicleNumber) {
        return userService.addVehicle(phoneNumber, vehicleNumber) ? "Vehicle Added" : "Verification Required";
    }
}
