package com.example.ssm.dao;

import java.util.List;

import com.example.ssm.model.Card;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CardMapper {
	public List<Card> selectAllCardsByPage(@Param("start") int start, @Param("pageSize") int pageSize);

	public int selectCardCount();

	public Card selectCardById(@Param("id") int id);

	public int addCard(Card card);

	public int updateCard(Card card);

	public int deleteCardById(@Param("id") int id);
}
