package parkqwik.park.Service;


import org.springframework.stereotype.Service;
import parkqwik.park.Model.User;
import parkqwik.park.Repository.UserRepository;

import java.util.Optional;
import java.util.Random;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final Random random = new Random();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String sendOtp(String phoneNumber) {
        String otp = String.format("%04d", random.nextInt(10000));
        Optional<User> existingUser = userRepository.findByPhoneNumber(phoneNumber);

        User user = existingUser.orElse(new User());
        user.setPhoneNumber(phoneNumber);
        user.setOtp(otp);
        user.setVerified(false);
        userRepository.save(user);

        // For now we just print OTP (later can send via SMS)
        System.out.println("OTP for " + phoneNumber + " is: " + otp);
        return otp;
    }

    public boolean verifyOtp(String phoneNumber, String otp) {
        Optional<User> userOpt = userRepository.findByPhoneNumber(phoneNumber);
        if (userOpt.isPresent() && otp.equals(userOpt.get().getOtp())) {
            User user = userOpt.get();
            user.setVerified(true);
            userRepository.save(user);
            return true;
        }
        return false;
    }

    public boolean addVehicle(String phoneNumber, String vehicleNumber) {
        Optional<User> userOpt = userRepository.findByPhoneNumber(phoneNumber);
        if (userOpt.isPresent() && userOpt.get().isVerified()) {
            User user = userOpt.get();
            user.setVehicleNumber(vehicleNumber);
            userRepository.save(user);
            return true;
        }
        return false;
    }
}
