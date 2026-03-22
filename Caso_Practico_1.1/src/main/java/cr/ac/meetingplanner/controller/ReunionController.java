package cr.ac.meetingplanner.controller;

import cr.ac.meetingplanner.model.Reunion;
import cr.ac.meetingplanner.service.ReunionService;
import cr.ac.meetingplanner.service.SalaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reuniones")
public class ReunionController {

    @Autowired
    private ReunionService reunionService;

    @Autowired
    private SalaService salaService;

    @GetMapping
public String listar(Model model) {

    model.addAttribute("reuniones", reunionService.listar());
    model.addAttribute("salas", salaService.listar());

    model.addAttribute("salaService", salaService); // 👈 IMPORTANTE

    model.addAttribute("reunion", new Reunion());

    return "reuniones";
    }

    @PostMapping("/guardar")
    public String guardar(Reunion r) {
        reunionService.guardar(r);
        return "redirect:/reuniones";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        reunionService.eliminar(id);
        return "redirect:/reuniones";
    }
}