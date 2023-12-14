package edu.bbte.idde.keim2152.backend.config;

import lombok.Data;
import lombok.ToString;

@Data
public class Config {
    private String jdbcDriverClass;
    private String jdbcDbUrl;
    private String jdbcUserName;
    @ToString.Exclude
    private String jdbcUserPassword;
    private Integer jdbcPoolSize;

}
