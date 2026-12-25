package helpdesk;

import java.util.ArrayList;
import java.util.List;

public class CentralDemandas {
    private List<Demanda> demandas = new ArrayList<>();

    public void registrar(Demanda demanda) {
        demandas.add(demanda);
    }

    public List<Demanda> listarPara(Usuario usuario) {
        if (usuario.getPerfil() == Perfil.TECNICO) {
            return demandas;
        }
        List<Demanda> encontradas = new ArrayList<>();
        for (Demanda demanda : demandas) {
            if (demanda.getSolicitante() == usuario) {
                encontradas.add(demanda);
            }
        }
        return encontradas;
    }
}
