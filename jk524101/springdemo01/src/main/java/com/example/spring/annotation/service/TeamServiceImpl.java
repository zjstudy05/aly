package com.example.spring.annotation.service;
import com.example.spring.annotation.dao.TeamDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


//@Component
@Service
public class TeamServiceImpl implements TeamService{

@Autowired
    private TeamDao teamDao;
	
    @Override
    public void race() {
        teamDao.race();
        System.out.println("执行Service中的race方法");
    }
}
