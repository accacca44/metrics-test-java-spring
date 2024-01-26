package edu.bbte.idde.keim2152.backend.dto;

import lombok.Data;

import java.util.Collection;

@Data
public class IncomingUserBatchDto {
    private Collection<IncomingUserDto> userBatch;
}
