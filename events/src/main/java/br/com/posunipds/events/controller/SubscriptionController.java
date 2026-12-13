package br.com.posunipds.events.controller;

import br.com.posunipds.events.model.Session;
import br.com.posunipds.events.model.Subscription;
import br.com.posunipds.events.model.User;
import br.com.posunipds.events.service.ISubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

public class SubscriptionController {
    private ISubscriptionService subscriptionService;

    public SubscriptionController(ISubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping("/subscriptions")
    public ResponseEntity<Subscription> addSubscription(Subscription subscription) {
        return ResponseEntity.status(201).body(subscriptionService.addSubscription(subscription));
    }

    @GetMapping("/subscriptions/user/{id}")
    public ResponseEntity<List<Subscription>> getByUserId(@PathVariable Integer id) {
        User user = new User();
        user.setUserId(id);
        return ResponseEntity.ok(subscriptionService.getAllByUser(user));
    }

    @GetMapping("/subscriptions/session/{id}")
    public ResponseEntity<List<Subscription>> getBySessionId(@PathVariable Integer id) {
        Session session = new Session();
        session.setSessionId(id);
        return ResponseEntity.ok(subscriptionService.getAllBySession(session));
    }
}
