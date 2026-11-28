package com.hotusa.springbootproperties;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/config")
public class ConfigAdminController {

    private final FeatureProperties props;

    public ConfigAdminController(FeatureProperties props) {
        this.props = props;
    }

    public record UpdateFeatureRequest(
            @Size(min = 1, max = 200) String mensaje,
            @Min(1) @Max(10) Integer maxIntentos) {}

    public record FeatureSnapshot(String mensaje, int maxIntentos) {}

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public FeatureSnapshot get() {
        return new FeatureSnapshot(props.getMensaje(), props.getMaxIntentos());
    }

    @PatchMapping
    @PreAuthorize("hasRole('ADMIN')")
    public FeatureSnapshot update(@Valid @RequestBody UpdateFeatureRequest req) {
        if (req.mensaje() != null) props.setMensaje(req.mensaje());
        if (req.maxIntentos() != null) props.setMaxIntentos(req.maxIntentos());
        return get();
    }
}