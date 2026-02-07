package com.mail_service.mail_service.converter;

public class ObjectMapper {
    private ObjectMapper() {
    }

    public static <T> T map(Object source, Class<T> destinationClass) {
        try {
            T destinationObject = destinationClass.getDeclaredConstructor().newInstance();
            return destinationObject;
        } catch (Exception e) {
            throw new RuntimeException("Mapping failed", e);
        }
    }

}
