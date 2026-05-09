package com.example.reimbursement.mapper;

import com.example.reimbursement.entity.Notification;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface NotificationMapper {
    @Select("SELECT * FROM notifications WHERE user_id = #{userId} ORDER BY created_at DESC")
    List<Notification> findByUserId(Long userId);

    @Select("SELECT COUNT(*) FROM notifications WHERE user_id = #{userId} AND is_read = FALSE")
    int countUnread(Long userId);

    @Insert("INSERT INTO notifications (user_id, title, content, type) VALUES (#{userId}, #{title}, #{content}, #{type})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Notification notification);

    @Update("UPDATE notifications SET is_read = TRUE WHERE id = #{id}")
    int markAsRead(Long id);

    @Update("UPDATE notifications SET is_read = TRUE WHERE user_id = #{userId}")
    int markAllAsRead(Long userId);
}
