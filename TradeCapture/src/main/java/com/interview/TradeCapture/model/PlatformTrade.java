package com.interview.TradeCapture.model;

public class PlatformTrade {

    private String platformId;
    private CanonicalTrade trade;

    public CanonicalTrade getTrade() {
        return trade;
    }

    public void setTrade(CanonicalTrade trade) {
        this.trade = trade;
    }

    public String getPlatformId() {
        return platformId;
    }

    public void setPlatformId(String platformId) {
        this.platformId = platformId;
    }

    @Override
    public String toString() {
        return "PlatformTrade{" +
                "platformId='" + platformId + '\'' +
                ", trade=" + trade +
                '}';
    }
}
