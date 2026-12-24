package com.back.boundedContext.member.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import com.back.shared.member.domain.SourceMember;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import com.back.shared.member.dto.MemberDto;
import com.back.shared.member.event.MemberModifiedEvent;

@Entity
@Table(name = "MEMBER_MEMBER")
@NoArgsConstructor
@Getter
public class Member extends SourceMember {

    public Member(String username, String password, String nickname) {
        super(username, password, nickname);
    }

    public int increaseActivityScore(int amount) {

        if (amount == 0) return getActivityScore();

        setActivityScore(getActivityScore() + amount);

        publishEvent(
                new MemberModifiedEvent(new MemberDto(this))
        );

        return getActivityScore();
    }
}