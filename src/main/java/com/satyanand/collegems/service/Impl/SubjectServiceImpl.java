package com.satyanand.collegems.service.Impl;

import com.satyanand.collegems.entity.Subject;
import com.satyanand.collegems.repository.SubjectRepository;
import com.satyanand.collegems.service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;

    @Override
    public List<Subject> getAllSubjects() {

        return subjectRepository.findAll();
    }
}
