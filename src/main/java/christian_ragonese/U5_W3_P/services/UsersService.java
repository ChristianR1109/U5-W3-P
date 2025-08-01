package christian_ragonese.U5_W3_P.services;

import christian_ragonese.U5_W3_P.entities.User;
import christian_ragonese.U5_W3_P.exceptions.BadRequestException;
import christian_ragonese.U5_W3_P.exceptions.NotFoundException;
import christian_ragonese.U5_W3_P.payloads.NewUserDTO;
import christian_ragonese.U5_W3_P.repositories.UsersRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class UsersService {
    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private PasswordEncoder bcrypt;

    public User save(NewUserDTO payload) {
        this.usersRepository.findByEmail(payload.email()).ifPresent(user -> {
            throw new BadRequestException("L'email " + user.getEmail() + "è già in uso");
        });

        User newUser = new User(payload.name(), payload.surname(), payload.email(), bcrypt.encode(payload.password()));

        User savedUser = this.usersRepository.save(newUser);

        log.info("L'utente con id: " + savedUser.getId() + " è stato salvato correttamente!");

        return savedUser;

    }

    public Page<User> findAll(int pageNumber, int pageSize, String sortBy) {
        if (pageSize > 50) pageSize = 50;
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy).descending());
        return this.usersRepository.findAll(pageable);
    }

    public User findByEmail(String email) {
        return this.usersRepository.findByEmail(email).orElseThrow(() -> new NotFoundException("L'utente con l'email " + email + " non è stato trovato!"));
    }

    public User findById(UUID id) {
        return this.usersRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
    }
}
