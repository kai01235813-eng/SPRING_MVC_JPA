package com.oracle.oBootBoard02.dao;

import java.util.List;

import com.oracle.oBootBoard02.dto.BoardDto;

public interface BoardDao {
	List<BoardDto> boardList(BoardDto boardDto);
	int            totalBoard();
	BoardDto       detailBoard(int board_no);
	int            readCountUpdate(int board_no);
	int            boardUpdate(BoardDto boardDto);
	int            boardWrite(BoardDto boardDto);
	int            boardReplyWrite(BoardDto boardDto);
	int            deleteBoard(int board_no);
}
