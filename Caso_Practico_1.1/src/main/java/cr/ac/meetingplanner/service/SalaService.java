package cr.ac.meetingplanner.service;

import cr.ac.meetingplanner.model.Sala;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SalaService {

    private List<Sala> salas = new ArrayList<>();
    private Long contador = 1L;

    public List<Sala> listar() {
        return salas;
    }

    public void guardar(Sala sala) {
        sala.setId(contador++);
        salas.add(sala);
    }

    public void eliminar(Long id) {
        salas.removeIf(s -> s.getId().equals(id));
    }
    
    public Sala buscarPorId(Long id) {
    return salas.stream()
            .filter(s -> s.getId().equals(id))
            .findFirst()
            .orElse(null);
    }
    
    public void actualizar(Sala sala) {
    for (int i = 0; i < salas.size(); i++) {
        if (salas.get(i).getId().equals(sala.getId())) {
            salas.set(i, sala);
            return;
            }
        }
    }
}