package com.its.calcolatore;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/calcolatrice")
public class CalcolatriceController {

    // 0. MENU INIZIALE - URL Postman: http://localhost:8080/api/calcolatrice
    @GetMapping("")
    public String menuIniziale() {
        return "=== BENVENUTO NELLA CALCOLATRICE SPRING BOOT ===\n\n" +
                "Puoi effettuare le operazioni usando i seguenti link su Postman (ricorda di aggiungere ?n1=NUMERO&n2=NUMERO):\n\n" +
                "1) Addizione:       http://localhost:8080/api/calcolatrice/addizione\n" +
                "2) Sottrazione:     http://localhost:8080/api/calcolatrice/sottrazione\n" +
                "3) Moltiplicazione: http://localhost:8080/api/calcolatrice/moltiplicazione\n" +
                "4) Divisione:       http://localhost:8080/api/calcolatrice/divisione\n\n" +
                "Esempio d'uso: http://localhost:8080/api/calcolatrice/addizione?n1=10&n2=5";
    }

    // 1. ADDIZIONE
    @GetMapping("/addizione")
    public String addizione(@RequestParam double n1, @RequestParam double n2) {
        double risultato = n1 + n2;
        return "Il risultato dell'addizione tra i numeri " + n1 + " e " + n2 + " è: " + risultato;
    }

    // 2. SOTTRAZIONE
    @GetMapping("/sottrazione")
    public String sottrazione(@RequestParam double n1, @RequestParam double n2) {
        double risultato = n1 - n2;
        return "Il risultato della sottrazione tra i numeri " + n1 + " e " + n2 + " è: " + risultato;
    }

    // 3. MOLTIPLICAZIONE
    @GetMapping("/moltiplicazione")
    public String moltiplicazione(@RequestParam double n1, @RequestParam double n2) {
        double risultato = n1 * n2;
        return "Il risultato della moltiplicazione tra i numeri " + n1 + " e " + n2 + " è: " + risultato;
    }

    // 4. DIVISIONE
    @GetMapping("/divisione")
    public String divisione(@RequestParam double n1, @RequestParam double n2) {
        if (n2 == 0) {
            return "Errore: Impossibile dividere un numero per zero!";
        }
        double risultato = n1 / n2;
        return "Il risultato della divisione tra i numeri " + n1 + " e " + n2 + " è: " + risultato;
    }
}