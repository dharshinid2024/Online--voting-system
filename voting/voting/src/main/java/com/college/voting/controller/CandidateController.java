package com.college.voting.controller;

import com.college.voting.model.Candidate;
import com.college.voting.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidates")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    // Admin: Add candidate
    @PostMapping
    public Candidate addCandidate(@RequestBody Candidate candidate) {
        return candidateService.addCandidate(candidate);
    }

    // Student/Admin: View candidates
    @GetMapping
    public List<Candidate> getAllCandidates() {
        return candidateService.getAllCandidates();
    }

    // Admin: Update candidate
    @PutMapping("/{id}")
    public Candidate updateCandidate(@PathVariable Long id,
                                     @RequestBody Candidate candidate) {
        return candidateService.updateCandidate(id, candidate);
    }

    // Admin: Delete candidate
    @DeleteMapping("/{id}")
    public String deleteCandidate(@PathVariable Long id) {
        return candidateService.deleteCandidate(id);
    }

    // Admin/Student: View results
    @GetMapping("/results")
    public List<Candidate> getResults() {
        return candidateService.getResults();
    }
}