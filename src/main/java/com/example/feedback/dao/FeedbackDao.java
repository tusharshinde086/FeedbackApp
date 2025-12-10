package com.example.feedback.dao;

import java.util.ArrayList;
import java.util.List;
import com.example.feedback.model.Feedback;
import org.springframework.stereotype.Repository;

@Repository
public class FeedbackDao {
    private List<Feedback> list = new ArrayList<>();

    public List<Feedback> list() { return list; }

    public void save(Feedback f) {
        f.setId(list.size() + 1);
        list.add(f);
    }
} 

