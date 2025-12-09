package com.oracle.oBootBoard02.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.oracle.oBootBoard02.dto.BoardDto;
import com.oracle.oBootBoard02.dto.EmpDto;
import com.oracle.oBootBoard02.service.BoardService;
import com.oracle.oBootBoard02.service.EmpService;
import com.oracle.oBootBoard02.service.Paging;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping("/board")
@RequiredArgsConstructor
@Slf4j
public class BoardController {
	
	private final BoardService boardService;
	private final EmpService   empService;
	
	
	@GetMapping("/list")
	public String listPage(BoardDto boardDto, Model model) {
		System.out.println("BoardController listPage Start..");
		log.info("1.listPage boardDto -> {}", boardDto);
		int totalCount = boardService.totalBoard();
		System.out.println("BoardController listPage totalCount->"+totalCount);
		Paging page = new Paging(totalCount, boardDto.getCurrentPage());
		// 나중에 수정
		boardDto.setStart(page.getStart());
		boardDto.setEnd(page.getEnd());
		List<BoardDto> boardDtoList = boardService.boardList(boardDto);
		System.out.println("BoardController listPage boardDtoList->"+boardDtoList);
		
		model.addAttribute("boardDtoList", boardDtoList);
		model.addAttribute("totalCount"  , totalCount);
		model.addAttribute("page"        , page);
		return "board/list";
	}

	@GetMapping("/exec01")
	public String exec01() {
		System.out.println("BoardController exec01 Start..");
		
		return "board/exec01";
	}
	
	@GetMapping("/boardDetail")
	public String boardDetail(BoardDto boardDto, Model model) {
		System.out.println("BoardController boardDetail Start..");
        log.info("1.boardDetail boardDto -> {}", boardDto);
        BoardDto boardRtnDto = boardService.getSingleBoard(boardDto.getBoard_no());
        // 1. boardService에서 getSingleBoard 생성 
        // 2. boardDaoImpl에서 detailBoard 생성
        // 3. boardDaoImpl에서 mapper tkBoardSelOne 생성
        
        
        log.info("2.boardDetail boardRtnDto -> {}", boardRtnDto);
        model.addAttribute("boardDto", boardRtnDto);
		return "board/boardDetail";
	}
	
	@GetMapping("/modifyForm")
	public String modifyForm(BoardDto boardDto, Model model) {
		System.out.println("BoardController modifyForm Start..");
		log.info("1.modifyForm boardDto -> {}", boardDto);
		BoardDto boardRtnDto = boardService.getSingleBoard(boardDto.getBoard_no());
		log.info("2.modifyForm boardRtnDto -> {}", boardRtnDto);
		model.addAttribute("boardDto", boardRtnDto);
		

		return "board/boardModifyForm";
	}
	
	@PostMapping("/update")
	public String boardUpdate(BoardDto boardDto) {
		System.out.println("BoardController boardModify Start..");
		log.info("1.boardUpdate boardDto -> {}", boardDto);
		// 수정 처리 작업 필요 (service, dao, mapper->tkBoardUpdate)
		int boardUpdateCount = boardService.boardUpdate(boardDto);
		log.info("2.boardUpdate boardUpdateCount -> {}", boardUpdateCount);
		
        // controller 내에서 list로 redirect , 
		// 수정 후 상세보기로 이동하려면 "redirect:boardDetail?board_no=" + boardDto.getBoard_no() 사용
		return "redirect:list";
	}
	
	@GetMapping("/boardInForm")
	public String boardInForm(Model model) {
		System.out.println("board/boardInForm Start..");

	    List<EmpDto> empDtoList = empService.empAllList();

		model.addAttribute("empDtoList", empDtoList);

		return "board/boardInForm";
	}

	@PostMapping("boardWrite")
	public String boardWrite(BoardDto  boardDto) {
		System.out.println("board/boardWrite Strart...");
		System.out.println("board/boardWrite boardDto->"+boardDto);
		// 여러분의 Logic 
		int write_cnt = boardService.boardWrite(boardDto);
		log.info("Save write_cnt-->", write_cnt);
		return "redirect:list";
	}
	

	@GetMapping("/replyForm")
	public String replyForm(BoardDto  boardDto, Model model) {
		System.out.println("BoardController replyForm Start..");
		log.info("1.replyForm boardDto -> {}", boardDto);
		BoardDto  boardRtnDto = boardService.getSingleBoard(boardDto.getBoard_no());
	    List<EmpDto> empDtoList = empService.empAllList();

		model.addAttribute("boardDto"  , boardRtnDto);
		model.addAttribute("empDtoList", empDtoList);
		
		return "board/boardReplyForm";
	}
	
	@PostMapping("/replyWrite")
	public String boardReplyWrite(BoardDto boardDto) {
		System.out.println("board/boardReplyWrite Strart...");
		System.out.println("board/boardReplyWrite boardDto->" + boardDto);
		// 여러분의 Logic
		int reply_cnt = boardService.boardReplyWrite(boardDto);
		log.info("Save reply_cnt-->", reply_cnt);
		return "redirect:list";
	}
	
	
	@GetMapping("/deleteBoard")
	public String deleteBoard(BoardDto  boardDto , Model model) {
		System.out.println("BoardController board/deleteBoard Start...");
		System.out.println("BoardController board/deleteBoard boardDto->"+boardDto);
		int delCount = boardService.deleteBoard(boardDto.getBoard_no());

		return "redirect:list";
	}
	
}
