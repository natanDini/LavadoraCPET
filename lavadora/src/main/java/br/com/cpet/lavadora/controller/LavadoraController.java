package br.com.cpet.lavadora.controller;

import br.com.cpet.lavadora.model.ConsumoForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LavadoraController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("consumoForm", new ConsumoForm());
        return "index";
    }

    @PostMapping("/calcular")
    public String calcular(@ModelAttribute ConsumoForm form, Model model) {

        double[] valores = {
                form.getJan(), form.getFev(), form.getMar(),
                form.getAbr(), form.getMai(), form.getJun(),
                form.getJul(), form.getAgo(), form.getSet(),
                form.getOut(), form.getNov(), form.getDez()
        };

        String[] meses = {
                "Janeiro","Fevereiro","Março","Abril","Maio","Junho",
                "Julho","Agosto","Setembro","Outubro","Novembro","Dezembro"
        };

        double total = 0;
        int maior = 0;
        int menor = 0;

        for (int i = 0; i < 12; i++) {
            total += valores[i];

            if (valores[i] > valores[maior]) maior = i;
            if (valores[i] < valores[menor]) menor = i;
        }

        model.addAttribute("nome", form.getNomeAluno());
        model.addAttribute("total", total);
        model.addAttribute("mesMaior", meses[maior]);
        model.addAttribute("mesMenor", meses[menor]);

        return "resultado";
    }
}