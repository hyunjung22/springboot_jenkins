package com.mysite.sbb.question;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;


public interface QuestionRepository extends JpaRepository<Question, Integer>{
	//select * from question where subject = #{subject}
	Question findBySubject(String subject); 
	
	//select * from question where subject = #{subject} and content = #{content}
	Question findBySubjectAndContent(String subject, String content);
	
	//select * from question where subject like #{subject} || '%'
	List<Question> findBySubjectLike(String subject);
	
	//페이지 가져오기
	Page<Question> findAll(Pageable pagable);
	
    Page<Question> findAll(Specification<Question> spec, Pageable pageable);

}
