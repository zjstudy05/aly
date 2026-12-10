package com.example.aspectj.annotation.service.impl;

import com.example.aspectj.annotation.dao.TeamDao;
import com.example.aspectj.annotation.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("TeamService")
public class TeamServiceImpl implements TeamService {
	
@Autowired
	private TeamDao teamDao;

	//public void setTeamDao(TeamDao teamDao) {
//		this.teamDao = teamDao;
//	}

	@Override
	public void race() {
		System.out.println("service: service业务层实现类.");
		teamDao.race();

	}

	@Override
	public void add() {
		teamDao.add();
	}

	@Override
	public void delete() {
		teamDao.delete();
	}

	@Override
	public void select(int id) {
		teamDao.select(id);
	}
	@Override
	public String update(int id) {
		return teamDao.update(id);
	}
}
