package chapter12.collection;

import java.util.Objects;

public class Member implements Comparable<Member> {
    private int memberId;
    private String memberName;

    public Member(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemverId(int memberId) {
        this.memberId = memberId;
    }


    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Member member)) return false;
        return memberId == member.memberId && Objects.equals(memberName, member.memberName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(memberId, memberName);
    }

    @Override
    public String toString() {
        return String.format("%s회원님의 아이디는 %d 입니다.", memberName, memberId);

    }

    @Override
    // 오름차순으로 정렬하는 규칙
    // 현재 객체의 값이 비교 대상의 값보다 더 크면 양의 정수를 반환.
    // 현재 객체의 값이 비교 대상의 값과 같으면 0을 반환.
    // 현재 객체의 값이 비교 대상의 값보다 더 작으면 음의 정수를 반환.

    public int compareTo(Member o) {
      //  return this.memberId - o.memberId;
    return memberName.compareTo(o.memberName);

    }
}