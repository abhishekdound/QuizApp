package com.ABD.QUIZAPP.Repo;

import com.ABD.QUIZAPP.Model.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Questions,Integer> {

    List<Questions> findByCategory(String topic);
    @Query(value = "select * from questions_table q where category=:category order by random() limit :numq",nativeQuery = true)
    List<Questions> findByCategoryAndNumber(@Param("category") String category,@Param("numq") int numQ);
}
