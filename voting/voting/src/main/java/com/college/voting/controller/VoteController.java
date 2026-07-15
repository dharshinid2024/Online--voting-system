package com.college.voting.controller;

import com.college.voting.model.Vote;
import com.college.voting.service.VoteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VoteController {
    @Autowired
    VoteService s;
    @GetMapping("vote")
    public List<Vote> getAllVote(){
        return s.getAllVote();
    }
    @GetMapping("vote/{id}")
    public Vote getVoteById(@PathVariable("id") int id) {
        return s.getVoteById(id);
    }
    @PostMapping("vote")
    public Vote addVote(@Valid @RequestBody Vote vote){
        System.out.println("Vote API HIT");
        return s.addVote(vote);
    }
    @PutMapping("vote")
    public String updateVote(@RequestBody Vote vote){
        s.updateVote(vote);
        return "vote updated";

    }
    @DeleteMapping("vote")
    public String deleteAllVotes(){
        s.deleteAllVotes();
        return "All vote deleted";
    }
    @DeleteMapping("vote/{id}")
    public String deleteById(@PathVariable("id") int voteId) {
        return s.deleteById(voteId);
    }
}