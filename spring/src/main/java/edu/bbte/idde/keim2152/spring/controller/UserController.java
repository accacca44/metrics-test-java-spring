package edu.bbte.idde.keim2152.spring.controller;

import edu.bbte.idde.keim2152.spring.service.exception.MissingException;
import edu.bbte.idde.keim2152.spring.service.exception.ServiceEntityNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

import edu.bbte.idde.keim2152.spring.model.dto.incoming.UserIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.ResponseMessageDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.UserDetailedDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.UserReducedDto;
import edu.bbte.idde.keim2152.spring.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @Value("${failOnDeleteMissing}")
    Boolean failOnDeleteMissing;

    @Value("${isDeleteMissingFatal}")
    Boolean isDeleteMissingFatal;

    @GetMapping("/{id}")
    public UserDetailedDto findById(@PathVariable Long id) {
        log.info("GET /api/users/" + id);
        UserDetailedDto userDetailedDto = userService.findById(id);

        log.info("Response: " + userDetailedDto);
        return userDetailedDto;
    }

    @GetMapping
    public Collection<UserReducedDto> findAll(@RequestParam(required = false) String email) {
        if (null != email) {
            return findAllByEmail(email);
        }
        
        log.info("GET /api/users");
        Collection<UserReducedDto> userReducedDtos = userService.findAll();

        log.info("Respoonse: " + userReducedDtos);
        return userReducedDtos;
    }

    private Collection<UserReducedDto> findAllByEmail(String email) {
        log.info("GET /api/users?email=" + email);
        Collection<UserReducedDto> userReducedDtos = userService.findByEmail(email);

        log.info("Respoonse: " + userReducedDtos);
        return userReducedDtos;
    }

    @PostMapping
    public UserDetailedDto create(@RequestBody @Valid UserIncomingDto userIncomingDto) {
        log.info("POST /api/users");
        UserDetailedDto userDetailedDto = userService.create(userIncomingDto);

        log.info("Response: " + userDetailedDto);
        return userDetailedDto;
    }

    @PutMapping("/{id}")
    public UserDetailedDto update(@PathVariable Long id, @RequestBody @Valid UserIncomingDto userIncomingDto) {
        log.info("PUT /api/users/" + id);
        UserDetailedDto userDetailedDto = userService.update(id, userIncomingDto);

        log.info("Response: " + userDetailedDto);
        return userDetailedDto;
    }

    @DeleteMapping("/{id}")
    public ResponseMessageDto delete(@PathVariable Long id) {
        log.info("DELETE /api/users/" + id);

        userService.delete(id, failOnDeleteMissing);

        ResponseMessageDto responseMessageDto = new ResponseMessageDto("User deleted successfully");
        log.info("Response: " + responseMessageDto);
        return responseMessageDto;
    }

    @ExceptionHandler(MissingException.class)
    public ResponseMessageDto handle(MissingException ex) {
        if (isDeleteMissingFatal) {
            return new ResponseMessageDto("RESP CODE + 500: ");
        }
        return new ResponseMessageDto("RESP CODE + 404");
    }
}
