package com.interview.TradeCapture.util;

import com.interview.TradeCapture.model.CanonicalTrade;
import com.interview.TradeCapture.model.PlatformTrade;
import org.springframework.stereotype.Component;

@Component
public class TradeTransformer {

    public CanonicalTrade transform(CanonicalTrade t) {
        CanonicalTrade transformed = new CanonicalTrade();

        transformed.setPlatformId(t.getPlatformId());
        transformed.setAmount(t.getAmount());
        transformed.setTradeType(t.getTradeType());
        transformed.setSecurityId(t.getSecurityId());
        transformed.setTradeTimestamp(t.getTradeTimestamp());
        transformed.setAccountNumber(mask(t.getAccountNumber()));

        return transformed;
    }

    private String mask(String ac) {
        if (ac == null || ac.length() < 4) {
            return "****";
        }

        return "****" + ac.substring(ac.length() - 4);
    }

    public PlatformTrade toPlatform(CanonicalTrade transformed) {
        PlatformTrade platformTrade = new PlatformTrade();
        platformTrade.setPlatformId(transformed.getPlatformId());
        platformTrade.setTrade(transformed);

        return platformTrade;
    }
}
