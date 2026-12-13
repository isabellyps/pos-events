package br.com.posunipds.events.repository;

import br.com.posunipds.events.model.Session;
import br.com.posunipds.events.model.Subscription;
import br.com.posunipds.events.model.SubscriptionID;
import br.com.posunipds.events.model.User;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface SubscriptionRepository extends ListCrudRepository<Subscription, SubscriptionID> {
    List<Subscription> findByIdUser(User user);
    List<Subscription> findByIdSession(Session session);
}
