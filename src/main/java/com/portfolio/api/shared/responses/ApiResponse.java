package com.portfolio.api.shared.responses;

public class ApiResponse<T> {
    private boolean success;
    private String message;
    private boolean error;
    private T data;

    public ApiResponse() {}

    public ApiResponse(boolean success, String message, boolean error, T data) {
        this.success = success;
        this.message = message;
        this.error = error;
        this.data = data;
    }

    // Convenient constructor that automatically sets error based on success
    public ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.error = !success; // If not successful, it's an error
        this.data = data;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    // Static factory methods for convenience
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data);
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, "Operación exitosa", data);
    }

    public static <T> ApiResponse<T> error(String message, T data) {
        return new ApiResponse<>(false, message, data);
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null);
    }
}
