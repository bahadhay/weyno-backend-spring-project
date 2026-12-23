package tn.weyno.bus.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import tn.weyno.bus.dto.BusDTO;
import tn.weyno.bus.service.IServiceBus;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Couche Présentation : n'utilise que l'interface du service et des DTO. */
@RestController
@RequestMapping("/api/bus")
@AllArgsConstructor
public class BusRestController {

    private final IServiceBus serviceBus;

    @GetMapping
    public List<BusDTO> getAll() { return serviceBus.getAll(); }

    // utilisé aussi par voyage-service via OpenFeign
    @GetMapping("/{id}")
    public BusDTO getById(@PathVariable Long id) { return serviceBus.getById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BusDTO ajouter(@Valid @RequestBody BusDTO dto) { return serviceBus.ajouter(dto); }

    @PutMapping("/{id}/etat")
    public BusDTO changerEtat(@PathVariable Long id, @RequestParam String etat) {
        return serviceBus.changerEtat(id, etat);
    }
}
