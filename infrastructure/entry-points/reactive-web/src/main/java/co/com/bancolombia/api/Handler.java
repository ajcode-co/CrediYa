package co.com.bancolombia.api;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.transaction.reactive.TransactionalOperator;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.Validator;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import co.com.bancolombia.api.dto.UserDTO;
import co.com.bancolombia.api.exception.ValidationException;
import co.com.bancolombia.model.user.User;
import co.com.bancolombia.usecase.user.UserUseCase;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {

    private final Logger log = LoggerFactory.getLogger(Handler.class);
    private final TransactionalOperator transactionalOperator;
    private final UserUseCase userUseCase;
    private final Validator validator;

    public Mono<ServerResponse> listenSaveUser(ServerRequest serverRequest) {
        log.debug("listenSaveUser start path={} method={}", serverRequest.path(), serverRequest.method().name());
        return serverRequest.bodyToMono(UserDTO.class)
                .doOnNext(u -> log.debug("listenSaveUser with data: {} ", u.toString()))
                .flatMap(this::validateRequest)
                .map(u -> User.builder()
                    .firstName(u.getFirstName())
                    .lastName(u.getLastName())
                    .birthDate(u.getBirthDate())
                    .address(u.getAddress())
                    .phoneNumber(u.getPhoneNumber())
                    .email(u.getEmail())
                    .baseSalary(u.getBaseSalary())
                    .build())
                .flatMap(userUseCase::save)
                .as(transactionalOperator::transactional)
                .flatMap(saved -> ServerResponse.created(serverRequest.uriBuilder().path("/{id}").build(saved.getId()))
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(saved)
                );
    }

    private Mono<UserDTO> validateRequest(UserDTO requestDTO) {
        Errors errors = new BeanPropertyBindingResult(requestDTO, UserDTO.class.getName());
        validator.validate(requestDTO, errors);

        if (errors.hasErrors()) {
            Map<String, List<String>> fieldErrors = errors.getFieldErrors().stream()
                    .collect(Collectors.groupingBy(
                            FieldError::getField,
                            Collectors.mapping(FieldError::getDefaultMessage, Collectors.toList())
                    ));
            log.debug("Errors while listenSaveUser: {}", fieldErrors);
            throw new ValidationException(fieldErrors);
        }

        return Mono.just(requestDTO);
    }

    public Mono<ServerResponse> listenGETUseCase(ServerRequest serverRequest) {
        // useCase.logic();
        return ServerResponse.ok().bodyValue("");
    }

    public Mono<ServerResponse> listenGETOtherUseCase(ServerRequest serverRequest) {
        // useCase2.logic();
        return ServerResponse.ok().bodyValue("");
    }

    public Mono<ServerResponse> listenPOSTUseCase(ServerRequest serverRequest) {
        // useCase.logic();
        return ServerResponse.ok().bodyValue("");
    }

}
