package co.com.bancolombia.model.user.gateways;
import co.com.bancolombia.model.user.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserRepository {

    Mono<Boolean> existUserByEmail(String email);
    
    Mono<User> save(User user);

    Flux<User> findAll();

    Mono<User> findById(Long id);

    Mono<Void> deleteById(Long id);
}
