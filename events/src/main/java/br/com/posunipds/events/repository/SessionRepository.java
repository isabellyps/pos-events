package br.com.posunipds.events.repository;

import br.com.posunipds.events.model.Session;
import org.springframework.data.repository.ListCrudRepository;

public interface SessionRepository extends ListCrudRepository<Session, Integer> {
}
