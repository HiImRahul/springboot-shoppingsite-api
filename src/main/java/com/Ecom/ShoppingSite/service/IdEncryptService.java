package com.Ecom.ShoppingSite.service;

import org.hashids.Hashids;
import org.springframework.stereotype.Service;

@Service
public class IdEncryptService {

    private final Hashids hashids = new Hashids("mySuperSecretSaltKey", 8);

    public String encode(Long id) {
        return hashids.encode(id);
    }

    public Long decode(String encoded) {
        long[] decoded = hashids.decode(encoded);
        if (decoded.length == 0) {
            throw new IllegalArgumentException("Invalid ID");
        }
        return decoded[0];
    }
}
