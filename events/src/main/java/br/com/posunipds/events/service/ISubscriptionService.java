package br.com.posunipds.events.service;

import br.com.posunipds.events.model.Session;
import br.com.posunipds.events.model.Subscription;
import br.com.posunipds.events.model.User;

import java.util.List;

public interface ISubscriptionService {

    Subscription addSubscription(Subscription subscription);
    List<Subscription> getAllByUser(User user);
    List<Subscription> getAllBySession(Session session);
}
