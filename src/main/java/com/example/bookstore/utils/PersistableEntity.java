package com.example.bookstore.utils;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

import java.util.Date;

@Data
@NoArgsConstructor
@MappedSuperclass
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
public abstract class PersistableEntity<ID> extends BaseEntity<ID> {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private ID id;
    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ssZ", timezone = "Asia/Ho_Chi_Minh")
    private Date createDate;

    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ssZ", timezone = "Asia/Ho_Chi_Minh")
    private Date modifiedDate;

    @Version
    private Long version;

    private Integer status;

    private Long companyId;
    @CreatedBy
    private String createBy;
    @LastModifiedBy
    private String updateBy;

    @PrePersist
    public void preCreate() {
        createDate = modifiedDate = new Date();
        if (createBy == null) {
            createBy = Constants.SYSTEM;
        }
        if (updateBy == null) {
            updateBy = Constants.SYSTEM;
        }
        if (status == null) {
            status = Constants.ENTITY_ACTIVE;
        }
    }

    @PreUpdate
    void updateDate() {
        modifiedDate = new Date();
    }
}
