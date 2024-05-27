package com.example.tp.Models;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TestQuestionnaire extends Test{
    Set<Question> questions = new HashSet<>();

    public TestQuestionnaire (String nom,String capacite){
        super(nom,capacite);
    }



    @Override
    public float calculerScoreTotale(){
        float sum=0;
        for(Question q: questions){
            sum+=q.getScore();
        }
        return sum/questions.size();
    }


    public Question getQuestionByIndex(int ind){
        List<Question> questionList = new ArrayList<>(questions);
        return questionList.get(ind);
    }

    public void addQuestion(Question question) {
        if (!questions.contains(question)) {
            questions.add(question);
        } else {
            System.out.println("The question already exists in the set.");
        }
    }

    public void deleteQuestionByIndex(int index) {
        if (index < 0 || index >= questions.size()) {
            System.out.println("Invalid index. No question deleted.");
            return;
        }
        List<Question> questionList = new ArrayList<>(questions);
        questionList.remove(index);
        questions = new HashSet<>(questionList);
    }
}
