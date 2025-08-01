package christian_ragonese.U5_W3_P.services;

import christian_ragonese.U5_W3_P.entities.User;
import christian_ragonese.U5_W3_P.exceptions.BadRequestException;
import christian_ragonese.U5_W3_P.payloads.NewUserDTO;
import christian_ragonese.U5_W3_P.repositories.UsersRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UsersService {
    @Autowired
    private UsersRepository usersRepository;

    public User save(NewUserDTO payload) {
        this.usersRepository.findByEmail(payload.email()).ifPresent(user -> {
            throw new BadRequestException("L'email " + user.getEmail() + "è già in uso");
        });

        User newUser = new User(payload.name(), payload.surname(), payload.email(), payload.password());

        User savedUser = this.usersRepository.save(newUser);

        log.info("L'utente con id: " + savedUser.getId() + " è stato salvato correttamente!");

        return savedUser;

    }

    public Page<User> findAll(int pageNumber, int pageSize, String sortBy) {
        if (pageSize > 50) pageSize = 50;
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy).descending());
        return this.usersRepository.findAll(pageable);
    }

}
