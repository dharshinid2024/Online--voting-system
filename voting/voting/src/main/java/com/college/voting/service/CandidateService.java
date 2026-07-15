package com.college.voting.service;

import com.college.voting.model.Candidate;
import com.college.voting.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    public Candidate addCandidate(Candidate candidate) {
        return candidateRepository.save(candidate);
    }

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    public Candidate updateCandidate(Long id, Candidate updatedCandidate) {
        Candidate candidate = candidateRepository.findById(id).orElse(null);

        if (candidate == null) {
            return null;
        }

        candidate.setName(updatedCandidate.getName());
        candidate.setDepartment(updatedCandidate.getDepartment());
        candidate.setPosition(updatedCandidate.getPosition());

        return candidateRepository.save(candidate);
    }

    public String deleteCandidate(Long id) {
        candidateRepository.deleteById(id);
        return "Candidate deleted successfully";
    }

    public List<Candidate> getResults() {
        return candidateRepository.findAll();
    }
}