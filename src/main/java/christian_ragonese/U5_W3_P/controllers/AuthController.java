package christian_ragonese.U5_W3_P.controllers;

import christian_ragonese.U5_W3_P.entities.User;
import christian_ragonese.U5_W3_P.exceptions.ValidationException;
import christian_ragonese.U5_W3_P.payloads.LoginDTO;
import christian_ragonese.U5_W3_P.payloads.LoginRespDTO;
import christian_ragonese.U5_W3_P.payloads.NewUserDTO;
import christian_ragonese.U5_W3_P.payloads.NewUserRespDTO;
import christian_ragonese.U5_W3_P.services.AuthService;
import christian_ragonese.U5_W3_P.services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @Autowired
    private UsersService usersService;

    @PostMapping("/login")
    public LoginRespDTO login(@RequestBody LoginDTO body) {
        String accessToken = authService.checkCredentialsAndGenerateToken(body);
        return new LoginRespDTO(accessToken);
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public NewUserRespDTO save(@RequestBody @Validated NewUserDTO payload, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            //validationResult.getFieldErrors().forEach(fieldError -> System.out.println(fieldError.getDefaultMessage()));
            throw new ValidationException(validationResult.getFieldErrors()
                    .stream().map(fieldError -> fieldError.getDefaultMessage()).toList());
        } else {
            User newUser = this.usersService.save(payload);
            return new NewUserRespDTO(newUser.getId());
        }

    }

}
