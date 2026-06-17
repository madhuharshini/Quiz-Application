package com.microservices.questionservice.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.microservices.questionservice.model.Question;
import com.microservices.questionservice.model.QuestionWrapper;
import com.microservices.questionservice.model.Response;
import com.microservices.questionservice.repository.QuestionRepository;

@Service
public class QuestionService {

    private final QuestionRepository repository;

    public QuestionService(QuestionRepository repository) {
        this.repository = repository;
    }

    //method to get all the questions
    public ResponseEntity<List<Question>> getAllQuestions() {     

        try {
            return new ResponseEntity<>(repository.findAll(), HttpStatus.OK);
        } catch(Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    //method to get a question by category
    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {

        try {
            return new ResponseEntity<>(repository.findByCategory(category), HttpStatus.OK);
        } catch(Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    //method to add a new question
    public ResponseEntity<String> addQuestion(Question question) {

        try {
            repository.save(question);
            return new ResponseEntity<>("Successfully added the question", HttpStatus.CREATED);
        } catch(Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    //method to update the question
    public ResponseEntity<Question> updateQuestion(Question question, Integer id) {
        
        try {
            Optional<Question> existingQuestionOpt = repository.findById(id);

            if(existingQuestionOpt.isPresent()) {
                Question existingQuestion = existingQuestionOpt.get();
                existingQuestion.setQuestionTitle(question.getQuestionTitle());
                existingQuestion.setOption1(question.getOption1());
                existingQuestion.setOption2(question.getOption2());
                existingQuestion.setOption3(question.getOption3());
                existingQuestion.setOption4(question.getOption4());
                existingQuestion.setDifficultyLevel(question.getDifficultyLevel());
                existingQuestion.setCategory(question.getCategory());

                Question updatedQuestion = repository.save(existingQuestion);
                return new ResponseEntity<>(updatedQuestion, HttpStatus.OK);
            }      
            else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            } 
        } catch(Exception e) {
                e.printStackTrace();
                 return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    //method to delete a question
    public ResponseEntity<String> deleteQuestion(Integer id) {

        try {
            Optional<Question> existingQuestion = repository.findById(id);

            if(existingQuestion.isPresent()) {
                repository.deleteById(id);
                return new ResponseEntity<>("Question deleted successfully", HttpStatus.OK);
            }
            else {
                return new ResponseEntity<>("Question not found", HttpStatus.NOT_FOUND);
            }
        } catch(Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Error occured while deleting the question", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //method to get no of questions for the Quiz based on the category
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, Integer noOfQuestions) {

        try {
            List<Integer> questions = repository.findQuestionsByCategory(category, noOfQuestions);
            return new ResponseEntity<>(questions, HttpStatus.OK);
        }catch(Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        
    }

    //method to fetch the quiz questions by their IDs
    public ResponseEntity<List<QuestionWrapper>> getQuestionsByID(List<Integer> questionIds) {

        try {
            List<QuestionWrapper> wrappers = new ArrayList<>();

            for(Integer id : questionIds) {
                Optional<Question> questionOpt = repository.findById(id);

                if(questionOpt.isPresent()) {

                    Question question = questionOpt.get();
                    QuestionWrapper wrapper = new QuestionWrapper();

                    wrapper.setId(question.getId());
                    wrapper.setQuestionTitle(question.getQuestionTitle());
                    wrapper.setOption1(question.getOption1());
                    wrapper.setOption2(question.getOption2());
                    wrapper.setOption3(question.getOption3());
                    wrapper.setOption4(question.getOption4());

                    wrappers.add(wrapper);

                }             
            }
            return new ResponseEntity<>(wrappers, HttpStatus.OK);
        }catch(Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        
    }

    //method to get score based on the responses from the user
    public ResponseEntity<Integer> getScore(List<Response> responses) {
        
        try {
            int answer = 0;

            for(Response response : responses) {
                Optional<Question> questionOpt = repository.findById(response.getId());

                if(questionOpt.isPresent()) {
                    Question question = questionOpt.get();
                    
                    if(response.getResponse().equals(question.getCorrectAnswer())) {
                        answer++;
                    }

                }
            }
            return new ResponseEntity<>(answer, HttpStatus.OK);
        }catch(Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }





}
