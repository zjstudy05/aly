package com.example.ssm.controller;

import java.io.File;
import java.io.IOException;

import com.example.ssm.model.Card;
import com.example.ssm.model.MyUser;
import com.example.ssm.service.CardService;
import com.example.ssm.service.UserService;
import com.example.ssm.util.MyUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

/**
 * 名片管理：分页查询、添加、详情、修改、删除、修改密码、退出登录
 */
@Controller
@RequestMapping("/card")
@SuppressWarnings("all")
public class CardController {

	/** 每页显示条数 */
	private static final int PAGE_SIZE = 5;

	@Autowired
	private CardService cardService;

	@Autowired
	private UserService userService;

	/** 分页查询名片列表 */
	@GetMapping("/selectAllCardsByPage")
	public String selectAllCardsByPage(@RequestParam(value = "currentPage", defaultValue = "1") int currentPage,
									   @RequestParam(value = "act", required = false) String act,
									   Model model) {
		return cardService.selectAllCardsByPage(currentPage, PAGE_SIZE, act, model);
	}

	/** 跳转到添加名片页面 */
	@GetMapping("/toAddCard")
	public String toAddCard(Model model) {
		model.addAttribute("card", new Card());
		return "addCard";
	}

	/**
	 * 添加 / 修改名片。
	 * act=add 新增，act=update 修改；logo 为上传的照片，可为空（修改时不换图则保留原图）
	 */
	@PostMapping("/addCard")
	public String addCard(@ModelAttribute Card card,
						  @RequestParam(value = "logo", required = false) MultipartFile logo,
						  @RequestParam(value = "act", required = false) String act,
						  HttpServletRequest request) throws IOException {
		if (logo != null && !logo.isEmpty()) {
			String newFileName = MyUtil.getNewFileName(logo.getOriginalFilename());
			File dir = new File(getUploadDir(request));
			if (!dir.exists()) {
				dir.mkdirs();
			}
			logo.transferTo(new File(dir, newFileName));
			card.setLogoName(newFileName);
		}
		return cardService.addCard(card, act);
	}

	/** 名片详情；act=update 时进入修改页面 */
	@GetMapping("/detail")
	public String detail(@RequestParam("id") int id,
						 @RequestParam(value = "act", required = false) String act,
						 Model model) {
		return cardService.detail(id, act, model);
	}

	/** 删除名片，返回列表页地址供前端 ajax 跳转（必须以 / 开头，前端直接拼在项目名后面） */
	@PostMapping("/delete")
	@ResponseBody
	public String delete(@RequestParam("id") int id) {
		cardService.deleteCard(id);
		return "/card/selectAllCardsByPage?currentPage=1";
	}

	/** 跳转到修改密码页面 */
	@GetMapping("/toUpdatePwd")
	public String toUpdatePwd(HttpSession session, Model model) {
		MyUser user = (MyUser) session.getAttribute("userLogin");
		model.addAttribute("myuser", user);
		return "updatePwd";
	}

	/** 修改密码，成功后退出登录并要求重新登录 */
	@PostMapping("/updatePwd")
	public String updatePwd(@ModelAttribute("myuser") MyUser myUser, HttpSession session) {
		return userService.updatePwd(myUser, session);
	}

	/** 安全退出 */
	@GetMapping("/loginOut")
	public String loginOut(HttpSession session) {
		session.invalidate();
		return "redirect:/user/toLogin";
	}

	/**
	 * 照片保存目录：必须放在 classpath 的 static/images 下，
	 * 这样 addResourceHandlers 中 /static/** 的映射才能访问到新上传的图片。
	 */
	private String getUploadDir(HttpServletRequest request) {
		String realPath = request.getServletContext().getRealPath("/WEB-INF/classes/static/images");
		if (realPath == null) {
			// war 未解压部署时兜底，避免空指针
			realPath = System.getProperty("java.io.tmpdir") + File.separator + "ssm-images";
		}
		return realPath;
	}
}
