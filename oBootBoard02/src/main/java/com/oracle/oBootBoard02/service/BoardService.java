package com.oracle.oBootBoard02.service;

import java.util.List;
import com.oracle.oBootBoard02.dto.BoardDto;

public interface BoardService {
	List<BoardDto> boardList(BoardDto boardDto);
	int            totalBoard();
	BoardDto       getSingleBoard(int board_no);
	int            boardUpdate(BoardDto boardDto);
	int            boardWrite(BoardDto boardDto);
	int            boardReplyWrite(BoardDto boardDto);
	int            deleteBoard(int board_no);
}
