package tn.weyno.voyage.controller;

import lombok.AllArgsConstructor;
import tn.weyno.voyage.dto.VoyageRequest;
import tn.weyno.voyage.entity.Voyage;
import tn.weyno.voyage.service.IServiceVoyage;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/voyages")
@AllArgsConstructor
public class VoyageRestController {

    private final IServiceVoyage serviceVoyage;

    @GetMapping
    public List<Voyage> getAll() { return serviceVoyage.getAll(); }

    @GetMapping("/{id}")
    public Voyage getById(@PathVariable Long id) { return serviceVoyage.getById(id); }

    @GetMapping("/ligne/{ligneId}")
    public List<Voyage> getByLigne(@PathVariable Long ligneId) { return serviceVoyage.getByLigne(ligneId); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Voyage programmer(@RequestBody VoyageRequest request) { return serviceVoyage.programmer(request); }

    // ex. PUT /api/voyages/1/etat?etat=RETARD&minutes=10
    @PutMapping("/{id}/etat")
    public Voyage changerEtat(@PathVariable Long id, @RequestParam String etat,
                              @RequestParam(required = false) Integer minutes) {
        return serviceVoyage.changerEtat(id, etat, minutes);
    }
}
