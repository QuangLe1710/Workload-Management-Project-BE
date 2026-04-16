package com.cx.workload.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.apache.ibatis.type.Alias;

import java.time.LocalDateTime;

@Setter
@Getter
@Alias("Audit")
public class Audit {

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private LocalDateTime deletedAt;

    /**
     * Prepare audit fields before INSERT.
     * Call this from service or an interceptor.
     */
    public void preInsert() {
        LocalDateTime now = LocalDateTime.now();
        if (this.createdAt == null) this.createdAt = now;
        this.updatedAt = now;
    }

    /**
     * Prepare audit fields before UPDATE.
     * Call this from service or an interceptor.
     */
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Soft delete - mark as deleted.
     */
    public void softDelete() {
        this.deletedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Check if entity is soft deleted.
     */
    public boolean isDeleted() {
        return this.deletedAt != null;
    }

}
