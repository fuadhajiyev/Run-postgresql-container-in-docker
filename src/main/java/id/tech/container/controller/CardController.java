package id.tech.container.controller;

import id.tech.container.model.Card;
import id.tech.container.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardRepository cardRepository;

    @GetMapping
    public List<Card> getAllCards() {
        return cardRepository.findAll();
    }

    //http://localhost:8080/api/cards?id=1
    @GetMapping("/{id}")
    public Card getCardById(@PathVariable("id") Long id) {
        return cardRepository.findById(id).orElse(null);
    }

    // 1. Create Card
    @PostMapping
    public Card createCard(@RequestBody Card card) {
        card.setBlocked(false);
        return cardRepository.save(card);
    }

    // 2. Block Card
    @PostMapping("/{id}/block")
    public String blockCard(@PathVariable Long id) {
        Card card = cardRepository.findById(id).orElseThrow();
        card.setBlocked(true);
        cardRepository.save(card);
        return "CARD BLOCKED.";
    }

    // 3. Update Expiry Date
    @PutMapping("/{id}/expiry")
    public Card updateExpiry(@PathVariable Long id, @RequestParam String date) {
        Card card = cardRepository.findById(id).orElseThrow();
        card.setExpiryDate(LocalDate.parse(date));
        return cardRepository.save(card);
    }

    // 4. Increase Balance
    @PostMapping("/{id}/deposit")
    public Card increaseBalance(@PathVariable Long id, @RequestParam Double amount) {
        Card card = cardRepository.findById(id).orElseThrow();
        card.setBalance(card.getBalance() + amount);
        return cardRepository.save(card);
    }

    // 5. Unblock Card
    @PostMapping("/{id}/unblock")
    public String unblockCard(@PathVariable Long id) {
        Card card = cardRepository.findById(id).orElseThrow();
        card.setBlocked(false);
        cardRepository.save(card);
        return "CARD UNBLOCKED.";
    }
}