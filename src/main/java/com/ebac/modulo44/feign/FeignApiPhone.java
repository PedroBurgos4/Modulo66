package com.ebac.modulo44.feign;

import com.ebac.modulo44.dto.ResponseWrapper;
import com.ebac.modulo44.dto.Telefono;
import feign.Headers;
import feign.Param;
import feign.RequestLine;

import java.util.List;

public interface FeignApiPhone {
    @RequestLine("GET /telefonos")
    ResponseWrapper<List<Telefono>> getPhones();

    @RequestLine("GET /telefonos/{id}")
    ResponseWrapper<Telefono> getPhoneById(@Param("id") int id);

    @RequestLine("POST /telefonos")
    @Headers({"Content-Type: application/json"})
    ResponseWrapper<Telefono> createPhone(Telefono telefono);

    @RequestLine("PUT /telefonos/{id}")
    @Headers({"Content-Type: application/json"})
    ResponseWrapper<Telefono> updatePhone(Telefono telefono, @Param("id") int id);

    @RequestLine("DELETE /telefonos/{id}")
    void deletePhone(@Param("id") int id);
}
