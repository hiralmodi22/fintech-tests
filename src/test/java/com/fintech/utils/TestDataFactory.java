package com.fintech.utils;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TestDataFactory {
    public static class DataBuilder {
        private Map<String, Object> data = new HashMap<>();

        public DataBuilder name(String name){
            data.put("name", name);
            return this;
        }

        public DataBuilder email(String email){
            data.put("email", email);
            return this;
        }

        public DataBuilder accountType(String accountType){
            data.put("accountType", accountType);
            return this;
        }

        public DataBuilder userId(String userId){
            data.put("userId", userId);
            return this;
        }

        public DataBuilder amount(Double amount){
            data.put("amount", amount);
            return this;
        }

        public DataBuilder type(String type){
            data.put("type", type);
            return this;
        }

        public DataBuilder recipientId(String recipientId) {
            data.put("recipientId", recipientId);
            return this;
        }

        public Map<String, Object> build(){
            return new HashMap<>(data);
        }
    }

    public static DataBuilder getUserData(){
        return new DataBuilder()
                .name("John Doe")
                .email("john@example.com")
                .accountType("premium")
                .userId(UUID.randomUUID().toString());
    }

    public static DataBuilder getTransactionData(){
        return new DataBuilder()
                .userId(UUID.randomUUID().toString())
                .amount(100.50)
                .type("transfer")
                .recipientId(UUID.randomUUID().toString());
    }
}