package br.com.posunipds.events.service;

import br.com.posunipds.events.model.Session;

import java.security.Provider;
import java.util.List;

public interface ISessionService {
    Session addSession(Session session);
    Session getSessionById(Integer id);
    List<Session> getAllSessions();
}
