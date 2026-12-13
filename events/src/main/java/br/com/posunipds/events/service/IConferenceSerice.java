package br.com.posunipds.events.service;

import br.com.posunipds.events.model.Conference;

import java.util.List;

public interface IConferenceSerice {

    Conference addConference(Conference conference);
    Conference getConferenceById(Integer id);
    List<Conference> getAllConferences();
}
