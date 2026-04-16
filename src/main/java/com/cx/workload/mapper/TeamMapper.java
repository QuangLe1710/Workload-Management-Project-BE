package com.cx.workload.mapper;

import com.cx.workload.domain.request.GetAllTeamRequest;
import com.cx.workload.domain.response.TeamResponse;
import com.cx.workload.entity.Team;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface TeamMapper {

    Optional<TeamResponse> findById(@Param("id") Long id);

    boolean existsByCode(@Param("code") String code, @Param("id") Long id);

    /**
     * Tìm team mà user đang làm leader.
     * Trả về empty nếu user không lead team nào.
     */
    Optional<Team> findLeadingTeamByUserId(@Param("userId") Long userId);

    int insert(Team team);

    void update(@Param("team") Team team);

    /**
     * Chỉ cập nhật leader_id của team (dùng khi gán/hủy leader từ User CRUD)
     */
    void updateLeader(@Param("teamId") Long teamId, @Param("leaderId") Long leaderId);

    void deleteById(@Param("id") Long id);

    /**
     * Lấy danh sách code của các projects đang liên kết với team (chưa bị xóa mềm).
     */
    List<String> findLinkedProjectCodes(@Param("teamId") Long teamId);

    /**
     * Lấy danh sách employeeId của các employees đang liên kết với team (chưa bị xóa mềm).
     */
    List<String> findLinkedEmployeeIds(@Param("teamId") Long teamId);

    /**
     * Lấy danh sách username của các users đang liên kết với team (chưa bị xóa mềm).
     */
    List<String> findLinkedUsernames(@Param("teamId") Long teamId);

    List<TeamResponse> findAll(GetAllTeamRequest request);

    int count(GetAllTeamRequest request);

}
