package com.SuryaDharmasaputraSoerosoJBusIO.Controller;

/**
 * Generic class representing a response containing success status, a message, and a payload of type T.
 *
 * @param <T> The type of payload contained in the response
 */
public class BaseResponse<T> {
    public boolean success;
    public String message;
    public T payload;

    /**
     * Constructs a BaseResponse object.
     *
     * @param success Indicates the success status of the response
     * @param message A message associated with the response
     * @param payload The payload of type T contained in the response
     */
    public BaseResponse(boolean success, String message, T payload) {
        this.success = success;
        this.message = message;
        this.payload = payload;
    }
}
