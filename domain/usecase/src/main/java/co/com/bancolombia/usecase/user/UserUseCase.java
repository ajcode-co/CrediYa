package co.com.bancolombia.usecase.user;

import co.com.bancolombia.model.user.User;
import co.com.bancolombia.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class UserUseCase {
    private final UserRepository userRepository;
    //Here is were all the business rules are going to be validated
    
    public Mono<Boolean> existUserByEmail(String email){
        return userRepository.existUserByEmail(email);
    }

    public Mono<User> save(User user){
        return userRepository.existUserByEmail(user.getEmail())
                .flatMap(exist -> {
                    if(exist) return Mono.error(new IllegalStateException("The email is already registered"));
                    return userRepository.save(user);
                });

    }

    public Flux<User> findAll(){
        return userRepository.findAll();
    }
    public Mono<User> findById(Long id){
        return userRepository.findById(id);
    }
    public Mono<Void> deleteById(Long id){
        return userRepository.deleteById(id);
    }
}
