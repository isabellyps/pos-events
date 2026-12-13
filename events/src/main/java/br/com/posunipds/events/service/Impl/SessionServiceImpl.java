package br.com.posunipds.events.service.Impl;

import br.com.posunipds.events.exception.NotFoundException;
import br.com.posunipds.events.model.Session;
import br.com.posunipds.events.repository.SessionRepository;
import br.com.posunipds.events.service.ISessionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionServiceImpl implements ISessionService {

    private SessionRepository sessionRepository;

    public SessionServiceImpl(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Override
    public Session addSession(Session session) {
        return (Session) sessionRepository.save(session);
    }

    @Override
    public Session getSessionById(Integer id) {
        return sessionRepository.findById(id).orElseThrow(() -> new NotFoundException("SessionId:" + id + " not found"));
    }

    @Override
    public List<Session> getAllSessions() {
        return sessionRepository.findAll();
    }
}
