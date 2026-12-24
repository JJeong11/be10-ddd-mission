package com.back.boundedContext.market.domain;

import com.back.boundedContext.market.facade.MarketSyncMemberUseCase;
import com.back.shared.member.domain.ReplicaMember;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "MARKET_MEMBER")
@Getter@NoArgsConstructor
public class MarketMember extends ReplicaMember {

    public MarketMember(
            int id,
            LocalDateTime createDate,
            LocalDateTime modifyDate,
            String username,
            String password,
            String nickname,
            int activityscore
    ){
        super(id, createDate, modifyDate, username, password, nickname, activityscore);
    }



}
