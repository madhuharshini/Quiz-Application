package com.microservices.questionservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.microservices.questionservice.model.Question;
import com.microservices.questionservice.model.QuestionWrapper;
import com.microservices.questionservice.model.Response;
import com.microservices.questionservice.service.QuestionService;

@RestController
@RequestMapping("question")
public class QuestionController {

    private final QuestionService service;

    public QuestionController(QuestionService service) {
        this.service = service;
    }

    @GetMapping("allQuestions")
	public ResponseEntity<List<Question>> getAllQuestions() {
		return service.getAllQuestions();
	}

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category) {
        return service.getQuestionsByCategory(category);
    }

    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question) {
        return service.addQuestion(question);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<Question> updateQuestion(@RequestBody Question question, @PathVariable Integer id) {
        return service.updateQuestion(question, id);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable Integer id) {
        return service.deleteQuestion(id);
    }

    @GetMapping("generateQuestions")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String category, @RequestParam Integer noOfQuestions) {
        return service.getQuestionsForQuiz(category, noOfQuestions);
    }

    @PostMapping("getQuestionsById")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsByID(@RequestBody List<Integer> questionIds) {
        return service.getQuestionsByID(questionIds);
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses) {
        return service.getScore(responses);
    }

}
