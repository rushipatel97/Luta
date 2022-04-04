package com.luta.carbon.calculator.interfaces;

import com.google.gson.JsonElement;

public interface ResponseInterface {
    void success(JsonElement jsonElement, String apiTag);
}