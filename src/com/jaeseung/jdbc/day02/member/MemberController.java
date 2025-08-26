package com.jaeseung.jdbc.day02.member;
import java.util.List;
import com.jaeseung.jdbc.day02.member.MemberDAO;
import com.jaeseung.jdbc.day02.member.Member;
public class MemberController {
	private MemberDAO mDao;
	
	public MemberController() {
		mDao = new MemberDAO();
	}
	public Member findOneById(String memberId) {
		return null;
	}
	public List<Member> showMemberList() {
		List<Member> mList = mDao.selectList();
		return mList;
	}
	
	public int registerMember(Member member) {
		int result = mDao.insertMember(member);
		return result;
	}
	
	public int updateMember(Member member) {
		return 0;
	}
	
	public int deleteMember(String memberId) {
		return 0;
	}
}
