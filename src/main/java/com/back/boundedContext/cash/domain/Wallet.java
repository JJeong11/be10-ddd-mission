package com.back.boundedContext.cash.domain;

import com.back.shared.cash.dto.WalletDto;

import com.back.global.jpa.entity.BaseEntity;
import com.back.global.jpa.entity.BaseManualIdAndTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.CascadeType.REMOVE;

@Entity
@Table(name="Cash_Wallet")
@NoArgsConstructor
@Getter
public class Wallet extends BaseManualIdAndTime {

    public WalletDto toDto() {
        return new WalletDto(
                getId(),
                getCreateDate(),
                getModifyDate(),
                holder.getId(),
                holder.getNickname(),
                balance
        );
    }
    @ManyToOne(fetch = FetchType.LAZY)
    private CashMember holder;

    @Getter //잔액
    private long balance;

    @OneToMany(mappedBy = "wallet", cascade = {PERSIST, REMOVE}, orphanRemoval = true)
    private List<CashLog> cashLogs = new ArrayList<>();


    public Wallet(CashMember holder) {
        super(holder.getId());
        this.holder = holder;
    }
    public boolean hasBalance() {
        return balance > 0;
    }
    // 1. 핵심!!! 입금하면 balance에 반영해
    public void credit(long amount, CashLog.EventType eventType, String relTypeCode, int relId) {
        balance += amount;
        // 항상 log 같이 저장해야함
        addCashLog(amount, eventType, relTypeCode, relId);
    }

    public void credit(long amount, CashLog.EventType eventType, BaseEntity rel) {
        credit(amount, eventType, rel.getModelTypeCode(), rel.getId());
    }

    public void credit(long amount, CashLog.EventType eventType) {
        credit(amount, eventType, holder);
    }
    //1. 핵심!!! 출금하면 balance에 반영해
    public void debit(long amount, CashLog.EventType eventType, String relTypeCode, int relId) {
        balance -= amount;

        addCashLog(-amount, eventType, relTypeCode, relId);
    }

    public void debit(long amount, CashLog.EventType eventType, BaseEntity rel) {
        debit(amount, eventType, rel.getModelTypeCode(), rel.getId());
    }

    public void debit(long amount, CashLog.EventType eventType) {
        debit(amount, eventType, holder);
    }

    //cashlog->list 저장
    private CashLog addCashLog(long amount, CashLog.EventType eventType, String relTypeCode, int relId) {
        CashLog cashLog = new CashLog(
                eventType,
                relTypeCode,
                relId,
                holder,
                this,
                amount,
                balance
        );

        cashLogs.add(cashLog);

        return cashLog;
    }

}
