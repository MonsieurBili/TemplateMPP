package controller;

import service.ServicePlayer;
import domain.Player;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/login")
public class UserController {
    private final ServicePlayer servicePlayer;
    private static final Logger logger = LogManager.getLogger(UserController.class);


    public UserController(ServicePlayer servicePlayer) {
        this.servicePlayer = servicePlayer;
    }

    @PostMapping
    public ResponseEntity<?> login(@RequestBody Player player) {
        logger.info("Entered login method");
        Player player1= servicePlayer.login(player.getName());
        if (player1 == null) {
            logger.info("Player was not found response from Controller");
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        logger.info("Player was successfully logged in -> Controller");
        return ResponseEntity.ok(player1);
    }


}

