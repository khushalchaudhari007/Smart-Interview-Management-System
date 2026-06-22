package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Result;
import com.example.demo.repository.ResultRepository;

@Service
public class ResultService {

    @Autowired
    private ResultRepository resultRepository;

    public Result saveResult(Result result) {
        return resultRepository.save(result);
    }

    public List<Result> getAllResults() {
        return resultRepository.findAll();
    }

    public Result getResultById(Long id) {
        return resultRepository.findById(id).orElse(null);
    }

    public Result updateResult(Long id, Result updatedResult) {

        Result result = resultRepository.findById(id).orElse(null);

        if (result != null) {

            result.setCandidateName(updatedResult.getCandidateName());
            result.setInterviewRound(updatedResult.getInterviewRound());
            result.setResultStatus(updatedResult.getResultStatus());
            result.setRemarks(updatedResult.getRemarks());

            return resultRepository.save(result);
        }

        return null;
    }

    public void deleteResult(Long id) {
        resultRepository.deleteById(id);
    }
}