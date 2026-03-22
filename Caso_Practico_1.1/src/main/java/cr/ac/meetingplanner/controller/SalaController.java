package cr.ac.meetingplanner.controller;

import cr.ac.meetingplanner.model.Sala;
import cr.ac.meetingplanner.service.SalaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/salas")
public class SalaController {

    @Autowired
    private SalaService service;

    @GetMapping
    public String listar(Model model) {
    model.addAttribute("salas", service.listar());
    model.addAttribute("sala", new Sala()); // 👈 IMPORTANTE
    return "salas";
    }

    @PostMapping("/guardar")
    public String guardar(Sala sala) {

    if (sala.getId() == null) {
        service.guardar(sala);
     } else {
        service.actualizar(sala);
     }

    return "redirect:/salas";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/salas";
    }
    
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
    model.addAttribute("sala", service.buscarPorId(id));
    model.addAttribute("salas", service.listar());
    return "salas";
    }
}