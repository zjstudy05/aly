package com.example.ssm.service;

import java.util.List;

import com.example.ssm.dao.CardMapper;
import com.example.ssm.model.Card;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

@Service
@SuppressWarnings("all")
public class CardServiceImpl implements CardService {

	@Autowired
	private CardMapper cardMapper;

	@Override
	public String selectAllCardsByPage(int currentPage, int pageSize, String act, Model model) {
		int totalCount = cardMapper.selectCardCount();
		// 向上取整算出总页数
		int totalPage = (totalCount + pageSize - 1) / pageSize;
		// 页码越界修正
		if (currentPage < 1) {
			currentPage = 1;
		}
		if (totalPage > 0 && currentPage > totalPage) {
			currentPage = totalPage;
		}
		List<Card> allCards = cardMapper.selectAllCardsByPage((currentPage - 1) * pageSize, pageSize);
		model.addAttribute("allCards", allCards);
		model.addAttribute("currentPage", currentPage);
		model.addAttribute("totalPage", totalPage);
		model.addAttribute("act", act);
		return "main";
	}

	@Override
	public String addCard(Card card, String act) {
		if ("update".equals(act)) {
			cardMapper.updateCard(card);
		} else {
			cardMapper.addCard(card);
		}
		return "redirect:/card/selectAllCardsByPage?currentPage=1";
	}

	@Override
	public String detail(int id, String act, Model model) {
		Card card = cardMapper.selectCardById(id);
		if (card == null) {
			return "redirect:/card/selectAllCardsByPage?currentPage=1";
		}
		model.addAttribute("card", card);
		if ("update".equals(act)) {
			return "updateCard";
		}
		return "cardDetail";
	}

	@Override
	public void deleteCard(int id) {
		cardMapper.deleteCardById(id);
	}
}
