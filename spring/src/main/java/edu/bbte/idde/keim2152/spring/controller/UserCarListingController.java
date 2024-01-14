package edu.bbte.idde.keim2152.spring.controller;

import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import java.util.Collection;

import edu.bbte.idde.keim2152.spring.model.dto.incoming.CarListingIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.incoming.UserCarlistingIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingDetailedDto;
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

    @GetMapping("/carlistings") 
    public Collection<CarListingReducedDto> findAllByUserId(@PathVariable Long userId) {
        log.info("GET /api/users/" + userId + "/carlistings");
        var user = userService.findById(userId);
        var carListings = user.getCarListings();
        log.info("Response: " + carListings);
        return carListings;
    }

    @PostMapping("/carlistings")
    public UserDetailedDto createCarListingByUserId(@PathVariable Long userId, @RequestBody @Valid UserCarlistingIncomingDto userCarlistingIncomingDto) {
        log.info("POST /api/users/" + userId + "/carlistings");
        var user = userService.findById(userId);
        user = userService.createCarListing(userId, userCarlistingIncomingDto);
        log.info("Response: " + user);
        return user;
    }

    @DeleteMapping("/carlistings/{carListingId}")
    public UserDetailedDto deleteCarListingByUserId(@PathVariable Long userId, @PathVariable Long carListingId) {
        log.info("DELETE /api/users/" + userId + "/carlistings/" + carListingId);
        var user = userService.findById(userId);
        user = userService.deleteCarListing(userId, carListingId);
        log.info("Response: " + user);
        return user;
    }
}
