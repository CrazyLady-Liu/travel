package com.example.reimbursement.mapper;

import com.example.reimbursement.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {
    @Select("SELECT o.*, u1.nickname as publisherNickname, u2.nickname as takerNickname " +
            "FROM orders o " +
            "LEFT JOIN users u1 ON o.publisher_id = u1.id " +
            "LEFT JOIN users u2 ON o.taker_id = u2.id " +
            "WHERE o.status = 'PENDING' " +
            "ORDER BY o.created_at DESC")
    List<Order> findAllPending();

    @Select("SELECT o.*, u1.nickname as publisherNickname, u2.nickname as takerNickname " +
            "FROM orders o " +
            "LEFT JOIN users u1 ON o.publisher_id = u1.id " +
            "LEFT JOIN users u2 ON o.taker_id = u2.id " +
            "WHERE o.publisher_id = #{publisherId} " +
            "ORDER BY o.created_at DESC")
    List<Order> findByPublisherId(Long publisherId);

    @Select("SELECT o.*, u1.nickname as publisherNickname, u2.nickname as takerNickname " +
            "FROM orders o " +
            "LEFT JOIN users u1 ON o.publisher_id = u1.id " +
            "LEFT JOIN users u2 ON o.taker_id = u2.id " +
            "WHERE o.taker_id = #{takerId} " +
            "ORDER BY o.created_at DESC")
    List<Order> findByTakerId(Long takerId);

    @Select("SELECT o.*, u1.nickname as publisherNickname, u2.nickname as takerNickname " +
            "FROM orders o " +
            "LEFT JOIN users u1 ON o.publisher_id = u1.id " +
            "LEFT JOIN users u2 ON o.taker_id = u2.id " +
            "WHERE o.id = #{id}")
    Order findById(Long id);

    @Insert("INSERT INTO orders (publisher_id, pet_name, pet_type, pet_age, pet_gender, pet_breed, pet_weight, address, walk_date, walk_time, duration, reward, remark, status) " +
            "VALUES (#{publisherId}, #{petName}, #{petType}, #{petAge}, #{petGender}, #{petBreed}, #{petWeight}, #{address}, #{walkDate}, #{walkTime}, #{duration}, #{reward}, #{remark}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);

    @Update("UPDATE orders SET taker_id = #{takerId}, status = 'IN_PROGRESS', updated_at = CURRENT_TIMESTAMP WHERE id = #{id} AND status = 'PENDING'")
    int takeOrder(@Param("id") Long id, @Param("takerId") Long takerId);

    @Update("UPDATE orders SET status = 'COMPLETED', updated_at = CURRENT_TIMESTAMP WHERE id = #{id}")
    int completeOrder(Long id);

    @Update("UPDATE orders SET status = 'CANCELLED', updated_at = CURRENT_TIMESTAMP WHERE id = #{id}")
    int cancelOrder(Long id);
}
