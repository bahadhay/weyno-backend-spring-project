package tn.weyno.voyage.clients;

import tn.weyno.voyage.model.LigneModel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "LIGNE-SERVICE")
public interface LigneRestClient {
    @GetMapping("/api/lignes/{id}")
    LigneModel getLigneById(@PathVariable("id") Long id);
}
