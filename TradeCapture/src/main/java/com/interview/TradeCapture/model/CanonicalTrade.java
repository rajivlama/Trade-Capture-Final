package com.interview.TradeCapture.model;

import java.math.BigDecimal;
import java.time.Instant;

public class CanonicalTrade {

    private String platformId;
    private String accountNumber;
    private String securityId;
    private String tradeType;
    private BigDecimal amount;
    private Instant tradeTimestamp;


    public String getPlatformId() {
        return platformId;
    }

    public void setPlatformId(String platformId) {
        this.platformId = platformId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getSecurityId() {
        return securityId;
    }

    public void setSecurityId(String securityId) {
        this.securityId = securityId;
    }

    public String getTradeType() {
        return tradeType;
    }

    public void setTradeType(String tradeType) {
        this.tradeType = tradeType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Instant getTradeTimestamp() {
        return tradeTimestamp;
    }

    public void setTradeTimestamp(Instant tradeTimestamp) {
        this.tradeTimestamp = tradeTimestamp;
    }

    @Override
    public String toString() {
        return "CanonicalTrade{" +
                "platformId='" + platformId + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", securityId='" + securityId + '\'' +
                ", tradeType='" + tradeType + '\'' +
                ", amount=" + amount +
                ", tradeTimestamp=" + tradeTimestamp +
                '}';
    }
}
