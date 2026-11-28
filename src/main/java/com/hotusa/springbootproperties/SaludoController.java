package com.hotusa.springbootproperties;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController {
    private final FeatureProperties props;
    public SaludoController(FeatureProperties props) { this.props = props; }

    @GetMapping("/saludo")
    public String saludo() {
        return props.getMensaje(); // se lee en cada petición
    }
}
