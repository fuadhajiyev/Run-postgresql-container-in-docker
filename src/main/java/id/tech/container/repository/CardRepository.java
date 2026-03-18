package id.tech.container.repository;

import id.tech.container.model.Card;
import org.springframework.data.repository.ListCrudRepository;

public interface CardRepository extends ListCrudRepository<Card, Long> {
}