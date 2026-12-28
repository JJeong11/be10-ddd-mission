package com.back.global.jpa.entity;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;

import java.time.LocalDateTime;

import com.back.global.global.GlobalConfig;
import com.back.standard.modelType.HasModelTypeCode;

@MappedSuperclass
@Getter
// 모든 엔티티들의 조상
public abstract class BaseEntity implements HasModelTypeCode {
    public abstract int getId();

    public abstract LocalDateTime getCreateDate();

    public abstract LocalDateTime getModifyDate();

    @Override
    public String getModelTypeCode() {
        return this.getClass().getSimpleName();
    }

    // 각 엔티티마다 넣지 말고 BaseEntity에 한번에 넣고
    // event 종류는 여러개니까 Object로
    // protected: entity들만 쓸수있게 하려고(??)
    protected void publishEvent(Object event) {
        GlobalConfig.getEventPublisher().publish(event);
    }
}
