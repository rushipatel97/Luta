package com.luta.interfaces;

import com.google.gson.JsonElement;

public interface ResponseInterface {
    void success(JsonElement jsonElement, String apiTag);
}