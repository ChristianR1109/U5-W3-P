package christian_ragonese.U5_W3_P.services;

import christian_ragonese.U5_W3_P.entities.User;
import christian_ragonese.U5_W3_P.exceptions.UnauthorizedException;
import christian_ragonese.U5_W3_P.payloads.LoginDTO;
import christian_ragonese.U5_W3_P.tools.JWTTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UsersService usersService;

    @Autowired
    private JWTTools jwtTools;

    @Autowired
    private PasswordEncoder bcrypt;

    public String checkCredentialsAndGenerateToken(LoginDTO body) {
        // 1. Controllo credenziali
        // 1.1 Cerco nel DB se esiste uno user con quella email (quella fornita nel body)
        User found = this.usersService.findByEmail(body.email());
        // 1.2 Se esiste, verifico se la sua pw combacia con quella fornita nel body

        // 1.3 Se una delle 2 verifiche non va a buon fine --> punto 4
        if (bcrypt.matches(body.password(), found.getPassword())) {

            // 2. Se sono OK --> Generiamo il Token
            String accessToken = jwtTools.createToken(found);
            // 3. Ritorno il Token
            return accessToken;
        } else {
            // 4. Se le credenziali sono errate --> 401 (Unauthorized)
            throw new UnauthorizedException("Credenziali errate!");
        }
    }
}
