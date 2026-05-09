package com.example.reimbursement.mapper;

import com.example.reimbursement.entity.Message;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MessageMapper {
    @Insert("INSERT INTO message (user_id, title, content) VALUES (#{userId}, #{title}, #{content})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Message message);

    @Select("SELECT * FROM message WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<Message> selectByUserId(Long userId);

    @Update("UPDATE message SET is_read = TRUE WHERE id = #{id}")
    int markAsRead(Long id);

    @Select("SELECT COUNT(*) FROM message WHERE user_id = #{userId} AND is_read = FALSE")
    int countUnread(Long userId);
}
