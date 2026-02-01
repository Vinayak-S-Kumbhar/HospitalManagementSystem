package com.example.hospitalManagementSystem;

import com.example.hospitalManagementSystem.entity.Apoiment;
import com.example.hospitalManagementSystem.service.ApoimentService;
import com.example.hospitalManagementSystem.service.PatiantService;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;

import java.time.LocalDateTime;

import static org.hibernate.metamodel.model.domain.internal.PluralAttributeBuilder.build;


@SpringBootTest
@Transactional
@Commit
public class testCode {

    @Autowired
    private PatiantService patiantService;

    @Autowired
    private ApoimentService apoimentService;

    @Test
    public void test(){
//        System.out.println(patiantService.getPatiants());
    }

    @Test
    public void TestCode(){
        Apoiment apoiment = Apoiment.builder()
                .apoimentaTime(LocalDateTime.of(2025, 10, 11, 11, 30))
                .build();

//        apoimentService.CreateApoiment(apoiment,(long)2,(long)3);

    }
}
