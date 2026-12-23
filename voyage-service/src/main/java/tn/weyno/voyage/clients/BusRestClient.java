package tn.weyno.voyage.clients;

import tn.weyno.voyage.model.BusModel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Communication SYNCHRONE : Feign génère l'implémentation qui appelle
 * BUS-SERVICE (adresse trouvée dans Eureka) en HTTP GET.
 */
@FeignClient(name = "BUS-SERVICE")
public interface BusRestClient {
    @GetMapping("/api/bus/{id}")
    BusModel getBusById(@PathVariable("id") Long id);
}
