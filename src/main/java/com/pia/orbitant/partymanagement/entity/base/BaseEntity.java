package com.pia.orbitant.partymanagement.entity.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.MappedSuperclass;
import java.io.Serializable;

@Getter
@Setter
@MappedSuperclass
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class BaseEntity implements Serializable {

    private static final long serialVersionUID = -6818969543641125420L;

}
