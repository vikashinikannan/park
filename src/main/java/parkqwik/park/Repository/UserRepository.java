package parkqwik.park.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import parkqwik.park.Model.User;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByPhoneNumber(String phoneNumber);
}
