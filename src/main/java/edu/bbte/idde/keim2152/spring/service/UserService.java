package edu.bbte.idde.keim2152.spring.service;

import java.util.Collection;

import edu.bbte.idde.keim2152.spring.controller.UserCarListingController;
import edu.bbte.idde.keim2152.spring.model.dto.incoming.CarListingIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.incoming.UserCarlistingIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.incoming.UserIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingReducedDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.UserDetailedDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.UserReducedDto;

public interface UserService {

    UserDetailedDto create(UserIncomingDto userIncomingDto);
    
    UserDetailedDto update(Long id, UserIncomingDto userIncomingDto);

    void delete(Long id);

    UserDetailedDto findById(Long id);

    Collection<UserReducedDto> findAll();

    Collection<UserReducedDto> findByEmail(String name);

    UserDetailedDto createCarListing(Long userId, UserCarlistingIncomingDto userCarlistingIncomingDto);

    UserDetailedDto deleteCarListing(Long userId, Long carListingId);

    Collection<UserReducedDto> findAllPaginated(Integer page, Integer number, String attribute, Boolean isAsc);

    Collection<CarListingReducedDto> findCarsPaginatedByUser(Long userId,
                                                             Integer page,
                                                             Integer number,
                                                             String attribute,
                                                             Boolean isAsc);

    UserDetailedDto updateCarListing(Long userId, Long carListingId, UserCarlistingIncomingDto dto);
}
