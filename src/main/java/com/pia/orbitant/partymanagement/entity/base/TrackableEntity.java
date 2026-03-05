package com.pia.orbitant.partymanagement.entity.base;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.EntityListeners;
import javax.persistence.MappedSuperclass;
import javax.persistence.Version;
import java.time.OffsetDateTime;


@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public class TrackableEntity extends BaseEntity {

    @ApiModelProperty(name = "revision", value = "Version number of the entity")
    @Version
    private Long revision;

    @ApiModelProperty(name = "createdDate", value = "Date of creation")
    @CreatedDate
    private OffsetDateTime createdDate;

    @ApiModelProperty(name = "updatedDate", value = "Date of update")
    @LastModifiedDate
    private OffsetDateTime updatedDate;

    @ApiModelProperty(name = "createdBy", value = "Name of created by user")
    @CreatedBy
    private String createdBy;

    @ApiModelProperty(name = "updatedBy", value = "Name of updated by user")
    @LastModifiedBy
    private String updatedBy;
}
