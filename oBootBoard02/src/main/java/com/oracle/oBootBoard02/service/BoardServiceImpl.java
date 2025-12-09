package com.oracle.oBootBoard02.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.oracle.oBootBoard02.dao.BoardDao;
import com.oracle.oBootBoard02.dto.BoardDto;

import lombok.RequiredArgsConstructor;

// 구현체에 어노테이션 정의 
@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {
	
	private final BoardDao boardDao;

	@Override
	public List<BoardDto> boardList(BoardDto boardDto) {
		List<BoardDto> boardList = null;
		System.out.println("BoardServiceImpl boardList Start..");
		boardList = boardDao.boardList(boardDto);
		System.out.println("BoardServiceImpl boardList boardList->"+boardList);
		return boardList;
	}

	@Override
	public int totalBoard() {
		int totalBoardCnt = boardDao.totalBoard();
		System.out.println("BoardServiceImpl totalBoard totalBoardCnt->"+totalBoardCnt);
		return totalBoardCnt;
	}

	@Override
	public BoardDto getSingleBoard(int board_no) {
		System.out.println("BoardServiceImpl getSingleBoard Start..");
		System.out.println("BoardServiceImpl getSingleBoard board_no->"+ board_no);
		BoardDto boardDto = boardDao.detailBoard(board_no);
		int read_cnt      = boardDao.readCountUpdate(board_no);
		// session 업데이트 처리 -> tkReadUpdate(map id)
		System.out.println("BoardServiceImpl getSingleBoard read_cnt->"+ read_cnt);
		System.out.println("BoardServiceImpl getSingleBoard boardDto->"+ boardDto);
		return boardDto;
	}

	@Override
	public int boardUpdate(BoardDto boardDto) {
		System.out.println("BoardServiceImpl boardUpdate Start..");
		System.out.println("BoardServiceImpl boardUpdate boardDto->"+ boardDto);
		int updateCnt = boardDao.boardUpdate(boardDto);
		return updateCnt;
	}

	@Override
	public int boardWrite(BoardDto boardDto) {
		System.out.println("BoardServiceImpl boardWrite Start..");
		System.out.println("BoardServiceImpl boardWrite boardDto->"+ boardDto);
		int result = boardDao.boardWrite(boardDto);
		return result;
	}

	@Override
	public int boardReplyWrite(BoardDto boardDto) {
		int result = 0;
		System.out.println("BoardServiceImpl boardReplyWrite Start..");
		result = boardDao.boardReplyWrite(boardDto);
		return result;
	}

	@Override
	public int deleteBoard(int board_no) {
		int delCount = 0;
		System.out.println("BoardServiceImpl deleteBoard Start..");
		delCount = boardDao.deleteBoard(board_no);
		return 0;
	}

}
