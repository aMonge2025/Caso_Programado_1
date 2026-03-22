package cr.ac.meetingplanner.service;

import cr.ac.meetingplanner.model.Reunion;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReunionService {

    private List<Reunion> reuniones = new ArrayList<>();
    private Long contador = 1L;

    public List<Reunion> listar() {
        return reuniones;
    }

    public void guardar(Reunion r) {
        r.setId(contador++);
        reuniones.add(r);
    }

    public void eliminar(Long id) {
        reuniones.removeIf(r -> r.getId().equals(id));
    }
}