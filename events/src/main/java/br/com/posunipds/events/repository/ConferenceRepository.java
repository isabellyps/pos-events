package br.com.posunipds.events.repository;

import br.com.posunipds.events.model.Conference;
import org.springframework.data.repository.ListCrudRepository;

public interface ConferenceRepository extends ListCrudRepository<Conference, Integer> {
}
