package com.ebac.modulo44.feign;

import com.ebac.modulo44.dto.Telefono;
import com.ebac.modulo44.dto.Usuario;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.*;
@Slf4j
class FeignServicePhoneTest {
    public static FeignServicePhone feignServicePhone;
    public static FeignService feignService;

    @BeforeAll
    static void setUp() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.scan("com.ebac.modulo44.feign");
        context.refresh();

        FeignApiPhone feignApiPhone = (FeignApiPhone) context.getBean("feignApiPhone");
        String apiUrl = (String) context.getBean("apiUrl");
        FeignApiClient feignApiClient = (FeignApiClient) context.getBean("feignApiClient");


        feignServicePhone = new FeignServicePhone(feignApiPhone, apiUrl);
        feignService = new FeignService(feignApiClient, apiUrl);
    }


    @Test
    void getPhones() throws Exception {
        try {

        feignServicePhone.getPhones().getResponseEntity().getBody().forEach(System.out::println);
        }catch (Exception e){
            log.error("Error al obtener los teléfonos", e);
        }
    }

    @Test
    void getPhoneById() {
        Telefono telefono = feignServicePhone.getPhoneById(1).getResponseEntity().getBody();
        log.info("Teléfono: {}", telefono);
    }

    @Test
    void createPhone() {
        Usuario usuario= Usuario.builder()
                .idUsuario(2)
                .nombre("Pepe")
                .edad(30)
                .build();
        feignService.createUser(usuario);
        Telefono telefono = Telefono.builder()
                .numero("1234567899999")
                .tipoTelefono("Casa")
                .lada(55)
                .usuario(usuario)
                .build();
        feignServicePhone.createPhone(telefono);
    }

    @Test
    void updatePhone() {
        Telefono telefono = Telefono.builder()
                .numero("987654321")
                .tipoTelefono("Celular")
                .lada(55)
                .build();
       Telefono telefono1= feignServicePhone.updatePhone(1, telefono).getResponseEntity().getBody();
       log.info("Teléfono actualizado: {}", telefono1);
    }

    @Test
    void deletePhone() {
        int id=2;
        feignServicePhone.deletePhone(id);
        log.info("Teléfono eliminado con el id {}",id);
    }
}