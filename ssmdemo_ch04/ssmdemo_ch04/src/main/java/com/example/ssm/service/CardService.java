package com.example.ssm.service;

import com.example.ssm.model.Card;
import org.springframework.ui.Model;

/**
 * 名片业务接口
 */
public interface CardService {
	/** 分页查询名片列表，返回视图名 */
	public String selectAllCardsByPage(int currentPage, int pageSize, String act, Model model);

	/** 新增或修改名片（act=update 时为修改），返回视图名 */
	public String addCard(Card card, String act);

	/** 查询名片详情；act=update 时进入修改页面 */
	public String detail(int id, String act, Model model);

	/** 按主键删除名片 */
	public void deleteCard(int id);
}
