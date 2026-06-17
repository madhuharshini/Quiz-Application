package com.microservices.quizservice.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.microservices.quizservice.feign.QuizInterface;
import com.microservices.quizservice.model.QuestionWrapper;
import com.microservices.quizservice.model.Quiz;
import com.microservices.quizservice.model.Response;
import com.microservices.quizservice.repository.QuizRepository;

@Service
public class QuizService {

    private final QuizRepository repo;

    private final QuizInterface quizInterface;

    public QuizService(QuizRepository repo, QuizInterface quizInterface) {
        this.repo = repo;
        this.quizInterface = quizInterface;
    }

    public ResponseEntity<String> createQuiz(String category, Integer noOfQuestions, String title) {

        List<Integer> questions = quizInterface.getQuestionsForQuiz(category, noOfQuestions).getBody();

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        repo.save(quiz);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsForQuiz(Integer id) {
        
        Quiz quiz = repo.findById(id).get();

        List<Integer> questionIds = quiz.getQuestionIds();
        ResponseEntity<List<QuestionWrapper>> questions = quizInterface.getQuestionsByID(questionIds);
        return questions;
    }

    public ResponseEntity<Integer> calculateScore(Integer id, List<Response> responses) {

        ResponseEntity<Integer> score = quizInterface.getScore(responses);
        return score;
    }

}
