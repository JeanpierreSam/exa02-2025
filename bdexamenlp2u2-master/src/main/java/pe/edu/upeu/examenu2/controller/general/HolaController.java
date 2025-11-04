package pe.edu.upeu.examenu2.controller.general;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class HolaController {
    @GetMapping
    public String ok() {
        return "funciona";
    }
}
