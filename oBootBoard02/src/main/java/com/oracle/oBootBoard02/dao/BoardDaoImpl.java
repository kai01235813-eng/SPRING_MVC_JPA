package com.oracle.oBootBoard02.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

import com.oracle.oBootBoard02.dto.BoardDto;

import lombok.RequiredArgsConstructor;

//구현체에 어노테이션 정의  --> Must
@Repository
@RequiredArgsConstructor
public class BoardDaoImpl implements BoardDao {

	private final PlatformTransactionManager transactionManager;
    // mybatis sqlSession 주입
	private final SqlSession session;
	
	@Override
	public List<BoardDto> boardList(BoardDto boardDto) {
		System.out.println("BoardDaoImpl boardList start...");
		System.out.println("BoardDaoImpl boardList boardDto->"+boardDto);
		List<BoardDto> boardList = null;
		
		try {
			//                          Map ID  Parameter
			boardList = session.selectList("tkBoardListAll",  boardDto);
			System.out.println("BoardDaoImpl boardList->"+boardList);
		} catch (Exception e) {
			System.out.println("BoardDaoImpl boardList e.getMessage()->"+e.getMessage());
		}
		
		return boardList;
	}

	@Override
	public int totalBoard() {
		// TODO Auto-generated method stub
		System.out.println("BoardDaoImpl totalBoard start...");
		int totalBoardCnt = 0;
		
		try {
			// Map ID                          tkTotalBoard
			totalBoardCnt = session.selectOne("tkTotalBoard");
			System.out.println("BoardDaoImpl totalBoard totalBoardCnt->" + totalBoardCnt);
		} catch (Exception e) {
			System.out.println("BoardDaoImpl totalBoard e.getMessage()->" + e.getMessage());
		}
		
		
		
		return totalBoardCnt;
	}

	@Override
	public BoardDto detailBoard(int board_no) {
		System.out.println("BoardDaoImpl detailBoard start...");
		System.out.println("BoardDaoImpl detailBoard board_no->"+ board_no);
		BoardDto boardDto = new BoardDto();
		try {
			// Map ID tkBoardSelOne
			boardDto = session.selectOne("tkBoardSelOne", board_no);
			System.out.println("BoardDaoImpl detailBoard boardDto->" + boardDto);
		} catch (Exception e) {
			System.out.println("BoardDaoImpl detailBoard e.getMessage()->" + e.getMessage());
		}
		return boardDto;
	}

	@Override
	public int readCountUpdate(int board_no) {
		System.out.println("BoardDaoImpl readCountUpdate start...");
		System.out.println("BoardDaoImpl readCountUpdate board_no->" + board_no);
		int updateCount = 0;
		try {
			// Map ID tkReadUpdate
			updateCount = session.update("tkReadCountUpdate", board_no);
			System.out.println("BoardDaoImpl readCountUpdate updateCount->" + updateCount);
		} catch (Exception e) {
			System.out.println("BoardDaoImpl readCountUpdate e.getMessage()->" + e.getMessage());
		}
		return updateCount;
	}

	@Override
	public int boardUpdate(BoardDto boardDto) {
		System.out.println("BoardDaoImpl boardUpdate start...");
		int updateCnt = 0;
		try {
			// Map ID tkBoardUpdate
			updateCnt = session.update("tkBoardUpdate", boardDto);
			System.out.println("BoardDaoImpl boardUpdate updateCnt->" + updateCnt);
			return updateCnt;
		} catch (Exception e) {
			System.out.println("BoardDaoImpl boardUpdate e.getMessage()->" + e.getMessage());
		}
		return updateCnt;
	}

	@Override
	public int boardWrite(BoardDto boardDto) {
		int result = 0;
		System.out.println("BoardDaoImpl boardWrite start...");
		
		try {
			// 게시판 초기 setting
			// ref는 입력시 고려 
			boardDto.setRead_count(0);
            boardDto.setRe_lvl(0);
            boardDto.setRe_step(0);
            
			// Map ID tkBoardInsert
			result = session.insert("tkBoardInsert", boardDto);
			System.out.println("BoardDaoImpl boardWrite result->" + result);
		} catch (Exception e) {
			System.out.println("BoardDaoImpl boardWrite e.getMessage()->" + e.getMessage());
		}
		return result;
	}

	@Override
	public int boardReplyWrite(BoardDto boardDto) {
		int result = 0;
		System.out.println("BoardDaoImpl boardReplyWrite start...");
		System.out.println("BoardDaoImpl boardReplyWrite boardDto->" + boardDto);
		TransactionStatus txStatus = transactionManager.getTransaction(new DefaultTransactionDefinition());
		// TODO Auto-generated method stub
		try
		{
			// 1. 홍해 기적
			replyShape(boardDto);
			// 2-1. System 기존 Setting
			boardDto.setRead_count(0);
			// 2-2. 댓글 기본 요소 setting
			boardDto.setRe_lvl(boardDto.getRe_lvl() + 1);
			boardDto.setRe_step(boardDto.getRe_step() + 1);
			// 3. 댓글 입력 처리
			result = session.insert("tkBoardReplyInsert", boardDto);
			// 4. transaction commit
			transactionManager.commit(txStatus);
		} catch (Exception e) {
			System.out.println("BoardDaoImpl boardReplyWrite e.getMessage()->" + e.getMessage());
			transactionManager.rollback(txStatus);
		}
		return result;
	}

	private void replyShape(BoardDto boardDto) {
		System.out.println("BoardDaoImpl replyShape start..");
		int updateCount= 0;
		try {
			updateCount = session.update("tkReplyShapeUpdate",boardDto);
		} catch (Exception e) {
			System.out.println("BoardDaoImpl replyShape Exception->"+e.getMessage());
		}
        System.out.println("BoardDaoImpl replyShape updateCount->"+updateCount);		
	}

	@Override
	public int deleteBoard(int board_no) {
		System.out.println("BoardDaoImpl deleteBoard start...");
		int delCount = 0;
		try {
			// Map ID tkBoardDelete
			delCount = session.delete("deleteBoard", board_no);
			System.out.println("BoardDaoImpl deleteBoard delCount->" + delCount);
			return delCount;
		} catch (Exception e) {
			System.out.println("BoardDaoImpl deleteBoard e.getMessage()->" + e.getMessage());
		}
		return delCount;
	}

	
	
	
	
	
	
	
	
	
}
