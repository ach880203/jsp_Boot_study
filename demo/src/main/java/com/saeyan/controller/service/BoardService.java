package com.saeyan.controller.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.saeyan.controller.repository.BoardRepository;
import com.saeyan.dto.BoardVO;

@Service
public class BoardService {

	@Autowired
	private BoardRepository boardRepository;

	public List<BoardVO> selectAllboard() {

		return boardRepository.selectAllBoards();

	}

	public void insertBoard(BoardVO vo) {

		boardRepository.insertBoard(vo);

	}

	public BoardVO selectOneByNum(int num) {
		 
		//조회수 증가
		boardRepository.updateReadCount(num);
		
		//조회 --- 기본키
		BoardVO vo = boardRepository.selectOneByNum(num);
		return vo;
	}

	public void deleteBoard(int num) {

		boardRepository.deleteBoard(num);
		
	}

	public void updateBoard(BoardVO vo) {
		
      boardRepository.updateBoard(vo);
		
	}

	
	

}
