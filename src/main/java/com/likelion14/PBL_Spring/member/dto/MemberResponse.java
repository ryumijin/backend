package com.likelion14.PBL_Spring.member.dto;

import com.likelion14.PBL_Spring.member.domain.Member;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

@Getter @Setter
public class MemberResponse {
    private Long id;
    private String name;
    private String major;
    private int generation;
    private String part;
    private String roleName;
    private String studentId;
    private String position;

    public static MemberResponse from(Member member) {
        MemberResponse response = new MemberResponse();
        response.id = member.getId();
        response.name = member.getName();
        response.major = member.getMajor();
        response.generation = member.getGeneration();
        response.part = member.getPart();
        response.roleName = member.getRoleType().getDisplayName();
        response.studentId = member.getStudentId();
        response.position = member.getPosition();
        return response;
    }

    public interface MemberRepository extends JpaRepository<Member, Long> {
        Optional<Member> findByName(String name);
        boolean existsByName(String name);

        @Query("select m from Member m where m.name = :name")
        Optional<Member> findByNameUsingJpql(String name);
    }
}
