package com.college.voting.service;

import com.college.voting.model.Candidate;
import com.college.voting.model.Vote;
import com.college.voting.repository.CandidateRepository;
import com.college.voting.repository.VoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class VoteService {
    @Autowired
    VoteRepository r;
    public List<Vote> getAllVote() {
        return r.findAll();
    }
    @Autowired
    private CandidateRepository candidateRepository;

    public Vote addVote(Vote vote) {

        Vote savedVote = r.save(vote);

        Candidate candidate =
                candidateRepository
                        .findById(vote.getCandidateId())
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Candidate not found"));

        candidate.setVoteCount(
                candidate.getVoteCount() + 1);

        candidateRepository.save(candidate);

        return savedVote;
    }
    public Vote getVoteById(int voteId){
        return r.findById(voteId).orElse(new Vote());
    }
    public  void updateVote(Vote vote){
        r.save(vote);
    }
    public String deleteById(int voteId) {
        if (r.existsById(voteId)) {
            r.deleteById(voteId);
            return "vote deleted";
        } else {
            return "vote not found";
        }
    }

    public void deleteAllVotes() {
        r.deleteAll();
    }

}