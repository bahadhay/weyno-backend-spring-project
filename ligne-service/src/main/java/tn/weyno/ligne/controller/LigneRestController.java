package tn.weyno.ligne.controller;

import lombok.AllArgsConstructor;
import tn.weyno.ligne.entity.Ligne;
import tn.weyno.ligne.entity.Station;
import tn.weyno.ligne.service.IServiceLigne;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lignes")
@AllArgsConstructor
public class LigneRestController {

    private final IServiceLigne serviceLigne;

    @GetMapping
    public List<Ligne> getAll() { return serviceLigne.getAll(); }

    // utilisé par voyage-service via OpenFeign
    @GetMapping("/{id}")
    public Ligne getById(@PathVariable Long id) { return serviceLigne.getById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ligne ajouter(@RequestBody Ligne ligne) { return serviceLigne.ajouter(ligne); }

    @PostMapping("/{id}/stations")
    @ResponseStatus(HttpStatus.CREATED)
    public Ligne ajouterStation(@PathVariable Long id, @RequestBody Station station) {
        return serviceLigne.ajouterStation(id, station);
    }
}
