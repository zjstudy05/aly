package com.example.aspectj.annotation.controller;



import com.example.aspectj.annotation.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class TeamController {
	
@Autowired
	private TeamService teamService;

	public void setTeamService(TeamService teamService) {
		this.teamService = teamService;
	}

	public void race() {
		System.out.println("controller: 控制层或者逻辑层.");
		teamService.race();

	}
	public void add(){
		teamService.add();
	}
	public void delete() {
		teamService.delete();
	}
	public void  select(int id){
		teamService.select(id);
	}

	public String  update(int id){
		return teamService.update(id);
	}
}
