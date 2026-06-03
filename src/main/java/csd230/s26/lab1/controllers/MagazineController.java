package csd230.s26.lab1.controllers;


import csd230.s26.lab1.entities.BookEntity;
import csd230.s26.lab1.entities.CartEntity;
import csd230.s26.lab1.entities.MagazineEntity;
import csd230.s26.lab1.repositories.BookRepository;
import csd230.s26.lab1.repositories.CartRepository;
import csd230.s26.lab1.repositories.MagazineRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/magazines")
public class MagazineController {
    private final MagazineRepository magazineRepository;
    private final CartRepository cartRepository;

    // Standard Constructor Injection
    public MagazineController(MagazineRepository magazineRepository, CartRepository cartRepository) {
        this.magazineRepository = magazineRepository;
        this.cartRepository = cartRepository;
    }

    @GetMapping
    public String listMagazine(Model model) {
        model.addAttribute("magazines", magazineRepository.findAll());
        return "listMagazine";
    }

    @GetMapping("/add")
    public String addMagazineForm(Model model) {
        model.addAttribute("magazines", new MagazineEntity());
        model.addAttribute("authors", magazineRepository.findAll());
        return "addMagazine";
    }

    @PostMapping("/save")
    public String saveMagazine(@ModelAttribute MagazineEntity magazine) {
        magazine.setTitle(magazine.getTitle());
        magazineRepository.save(magazine);
        return "redirect:/magazines";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        MagazineEntity magazine = magazineRepository.findById(id).orElse(null);
        model.addAttribute("magazines", magazine); // This object NOW HAS AN ID (e.g., 5)
        return "addMagazine";
    }

    @GetMapping("/delete/{id}")
    public String deleteMagazine(@PathVariable Long id) {
        MagazineEntity magazine = magazineRepository.findById(id).orElse(null);
        if (magazine != null) {
            // STEP 1: Remove book from all Many-to-Many Cart relationships
            for (CartEntity cart : magazine.getCarts()) {
                cart.getProducts().remove(magazine);
                cartRepository.save(cart);
            }
            // STEP 2: Now it is safe to delete
            magazineRepository.deleteById(id);
        }
        return "redirect:/magazines";
    }

}