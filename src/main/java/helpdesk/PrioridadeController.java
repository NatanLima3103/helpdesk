package helpdesk;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PrioridadeController {

    @GetMapping("/prioridades")
    public Prioridade[] listar() {
        return Prioridade.values();
    }

}
