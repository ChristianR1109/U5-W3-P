package christian_ragonese.U5_W3_P.controllers;


import christian_ragonese.U5_W3_P.entities.User;
import christian_ragonese.U5_W3_P.services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UsersController {
    @Autowired
    UsersService usersService;

    @GetMapping
    public Page<User> findAll(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "10") int size,
                              @RequestParam(defaultValue = "id") String sortBy
    ) {
        // Posso mettere dei valori di default per i query params, per far si che non ci siano errori se il client non li imposta
        return this.usersService.findAll(page, size, sortBy);
    }
}
