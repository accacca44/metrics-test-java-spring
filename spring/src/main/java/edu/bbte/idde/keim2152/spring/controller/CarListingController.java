package edu.bbte.idde.keim2152.spring.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.deser.std.CollectionDeserializer;

import edu.bbte.idde.keim2152.spring.model.dto.incoming.CarListingIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingDetailedDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingReducedDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.ResponseMessageDto;
import edu.bbte.idde.keim2152.spring.service.CarListingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import java.util.Collection;

@Slf4j
@RestController
@RequestMapping("/api/carlistings")
@RequiredArgsConstructor
public class CarListingController {
    private final CarListingService carListingService;


    @GetMapping("/{id}")
    public CarListingDetailedDto findById(@PathVariable Long id) {
        log.info("GET /api/carlistings/" + id);
        CarListingDetailedDto carListingDetailedDto = carListingService.findById(id);

        log.info("Response: " + carListingDetailedDto);
        return carListingDetailedDto;
    }

    @GetMapping
    public Collection<CarListingReducedDto> findAll(@RequestParam(required = false) String make) {
        if (null != make) {
            return findAllByMake(make);
        }

        log.info("GET /api/carlistings");
        Collection<CarListingReducedDto> carListingReducedDtos = carListingService.findAll();

        log.info("Respoonse: " + carListingReducedDtos);
        return carListingReducedDtos;
    }

    private Collection<CarListingReducedDto> findAllByMake(String make) {
        log.info("GET /api/carlistings?make=" + make);
        Collection<CarListingReducedDto> carListingReducedDtos = carListingService.findByMake(make);

        log.info("Respoonse: " + carListingReducedDtos);
        return carListingReducedDtos;
    }

    @PostMapping
    public CarListingDetailedDto create(@RequestBody @Valid CarListingIncomingDto carListingIncomingDto) {
        log.info("POST /api/carlistings");
        CarListingDetailedDto carListingDetailedDto = carListingService.create(carListingIncomingDto);

        log.info("Response: " + carListingDetailedDto);
        return carListingDetailedDto;
    }

    @PutMapping("/{id}")
    public CarListingDetailedDto update(@PathVariable Long id, @RequestBody @Valid CarListingIncomingDto carListingIncomingDto) {
        log.info("PUT /api/carlistings/" + id);
        CarListingDetailedDto carListingDetailedDto = carListingService.update(id, carListingIncomingDto);

        log.info("Response: " + carListingDetailedDto);
        return carListingDetailedDto;
    }

    @DeleteMapping("{id}")
    public ResponseMessageDto delete(@PathVariable Long id) {
        log.info("DELETE /api/carlistings/" + id);
        carListingService.delete(id);

        ResponseMessageDto resp = new ResponseMessageDto("Carlisting deleted");
        log.info("Response: " + resp);
        return resp;
    }

}
