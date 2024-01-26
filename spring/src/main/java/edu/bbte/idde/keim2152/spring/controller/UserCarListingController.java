package edu.bbte.idde.keim2152.spring.controller;

import edu.bbte.idde.keim2152.spring.model.dto.outgoing.ResponseMessageDto;
import edu.bbte.idde.keim2152.spring.service.exception.MissingException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

import edu.bbte.idde.keim2152.spring.model.dto.incoming.UserCarlistingIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingReducedDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.UserDetailedDto;
import edu.bbte.idde.keim2152.spring.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/users/{userId}")
@Profile({"jpa"})
public class UserCarListingController {
    private final UserService userService;

    @Value("${failOnDeleteMissing}")
    Boolean failOnDeleteMissing;

    @Value("${isDeleteMissingFatal}")
    Boolean isDeleteMissingFatal;

    @GetMapping("/carlistings") 
    public Collection<CarListingReducedDto> findAllByUserId(@PathVariable Long userId) {
        log.info("GET /api/users/" + userId + "/carlistings");
        var user = userService.findById(userId);
        var carListings = user.getCarListings();
        log.info("Response: " + carListings);
        return carListings;
    }

    @PostMapping("/carlistings")
    public UserDetailedDto createCarListingByUserId(@PathVariable Long userId, 
        @RequestBody @Valid UserCarlistingIncomingDto userCarlistingIncomingDto) {
        log.info("POST /api/users/" + userId + "/carlistings");
        var user = userService.createCarListing(userId, userCarlistingIncomingDto);
        log.info("Response: " + user);
        return user;
    }

    @DeleteMapping("/carlistings/{carListingId}")
    public UserDetailedDto deleteCarListingByUserId(@PathVariable Long userId, @PathVariable Long carListingId) {
        log.info("DELETE /api/users/" + userId + "/carlistings/" + carListingId);
        var user = userService.deleteCarListing(userId, carListingId);
        log.info("Response: " + user);
        return user;
    }

    @ExceptionHandler(MissingException.class)
    public ResponseMessageDto handle(MissingException ex) {
        if (isDeleteMissingFatal) {
            return new ResponseMessageDto("RESP CODE + 500: ");
        }
        return new ResponseMessageDto("RESP CODE + 404");
    }
}
