package br.com.posunipds.events.service.Impl;

import br.com.posunipds.events.exception.NotFoundException;
import br.com.posunipds.events.model.Conference;
import br.com.posunipds.events.repository.ConferenceRepository;
import br.com.posunipds.events.service.IConferenceSerice;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConferenceServiceImpl implements IConferenceSerice {

    private ConferenceRepository conferenceRepository;

    public ConferenceServiceImpl(ConferenceRepository conferenceRepository) {
        this.conferenceRepository = conferenceRepository;
    }

    @Override
    public Conference addConference(Conference conference) {
        return conferenceRepository.save(conference);
    }

    @Override
    public Conference getConferenceById(Integer id) {
        return conferenceRepository.findById(id).orElseThrow(() -> new NotFoundException("Conference not found: " + id));
    }

    @Override
    public List<Conference> getAllConferences() {
        return conferenceRepository.findAll();
    }
}
