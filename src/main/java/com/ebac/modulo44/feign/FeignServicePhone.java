package com.ebac.modulo44.feign;

import com.ebac.modulo44.dto.ResponseWrapper;
import com.ebac.modulo44.dto.Telefono;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
@Slf4j
public class FeignServicePhone {
    public final FeignApiPhone feignApiPhone;
    public final String apiUrl;

    @Autowired
    public FeignServicePhone(FeignApiPhone FeignApiPhone, String apiUrl) {
        this.feignApiPhone = FeignApiPhone;
        this.apiUrl = apiUrl;
    }
    public ResponseWrapper<List<Telefono>> getPhones() {
        log.info("Obteniendo teléfonos desde la api {}", apiUrl);
        if (!feignApiPhone.getPhones().isSuccess()) {
            log.error("Teléfonos no encontrados");
            return null;
        }
        return feignApiPhone.getPhones();
    }
    public ResponseWrapper<Telefono> getPhoneById(int id) {
        log.info("Obteniendo teléfono con id {}", id);

        if (id>0) {
            if (!feignApiPhone.getPhoneById(id).isSuccess()) {
                log.error("Teléfono no encontrado con id {}", id);
                return null;
            }
            return feignApiPhone.getPhoneById(id);
        }else{
            log.error("Id no valido {}", id);
            return null;
        }
    }
    public ResponseWrapper<Telefono> createPhone(Telefono telefono) {
        log.info("Creando Teléfono {}", telefono);
        return feignApiPhone.createPhone(telefono);
    }
    public ResponseWrapper<Telefono> updatePhone(int id, Telefono telefono) {
        log.info("Actualizando teléfono {}", telefono.getNumero());
        return feignApiPhone.updatePhone(telefono, id);
    }

    public void deletePhone(int id) {
        log.info("Eliminando teléfono con id {}", id);
        feignApiPhone.deletePhone(id);
    }
}
