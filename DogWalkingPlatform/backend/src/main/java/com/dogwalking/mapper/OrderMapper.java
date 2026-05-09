package com.dogwalking.mapper;

import com.dogwalking.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {
    
    @Select("SELECT o.*, " +
            "pu.nickname as publisherNickname, pu.avatar as publisherAvatar, " +
            "tu.nickname as takerNickname, tu.avatar as takerAvatar, " +
            "p.name as petName, p.type as petType, p.breed as petBreed, p.avatar as petAvatar " +
            "FROM orders o " +
            "LEFT JOIN users pu ON o.publisher_id = pu.id " +
            "LEFT JOIN users tu ON o.taker_id = tu.id " +
            "LEFT JOIN pets p ON o.pet_id = p.id " +
            "WHERE o.status = 'PENDING' " +
            "ORDER BY o.created_at DESC")
    List<Order> findAllPending();
    
    @Select("SELECT o.*, " +
            "pu.nickname as publisherNickname, pu.avatar as publisherAvatar, " +
            "tu.nickname as takerNickname, tu.avatar as takerAvatar, " +
            "p.name as petName, p.type as petType, p.breed as petBreed, p.avatar as petAvatar " +
            "FROM orders o " +
            "LEFT JOIN users pu ON o.publisher_id = pu.id " +
            "LEFT JOIN users tu ON o.taker_id = tu.id " +
            "LEFT JOIN pets p ON o.pet_id = p.id " +
            "WHERE o.publisher_id = #{publisherId} " +
            "ORDER BY o.created_at DESC")
    List<Order> findByPublisherId(Long publisherId);
    
    @Select("SELECT o.*, " +
            "pu.nickname as publisherNickname, pu.avatar as publisherAvatar, " +
            "tu.nickname as takerNickname, tu.avatar as takerAvatar, " +
            "p.name as petName, p.type as petType, p.breed as petBreed, p.avatar as petAvatar " +
            "FROM orders o " +
            "LEFT JOIN users pu ON o.publisher_id = pu.id " +
            "LEFT JOIN users tu ON o.taker_id = tu.id " +
            "LEFT JOIN pets p ON o.pet_id = p.id " +
            "WHERE o.taker_id = #{takerId} " +
            "ORDER BY o.created_at DESC")
    List<Order> findByTakerId(Long takerId);
    
    @Select("SELECT o.*, " +
            "pu.nickname as publisherNickname, pu.avatar as publisherAvatar, " +
            "tu.nickname as takerNickname, tu.avatar as takerAvatar, " +
            "p.name as petName, p.type as petType, p.breed as petBreed, p.avatar as petAvatar " +
            "FROM orders o " +
            "LEFT JOIN users pu ON o.publisher_id = pu.id " +
            "LEFT JOIN users tu ON o.taker_id = tu.id " +
            "LEFT JOIN pets p ON o.pet_id = p.id " +
            "WHERE o.id = #{id}")
    Order findById(Long id);
    
    @Insert("INSERT INTO orders (publisher_id, pet_id, title, description, address, longitude, latitude, " +
            "service_date, start_time, duration, reward, publisher_remark) " +
            "VALUES (#{publisherId}, #{petId}, #{title}, #{description}, #{address}, #{longitude}, #{latitude}, " +
            "#{serviceDate}, #{startTime}, #{duration}, #{reward}, #{publisherRemark})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);
    
    @Update("UPDATE orders SET taker_id = #{takerId}, status = 'IN_PROGRESS', updated_at = CURRENT_TIMESTAMP WHERE id = #{id} AND status = 'PENDING'")
    int takeOrder(@Param("id") Long id, @Param("takerId") Long takerId);
    
    @Update("UPDATE orders SET status = 'COMPLETED', updated_at = CURRENT_TIMESTAMP WHERE id = #{id}")
    int completeOrder(Long id);
    
    @Update("UPDATE orders SET status = 'CANCELLED', updated_at = CURRENT_TIMESTAMP WHERE id = #{id}")
    int cancelOrder(Long id);
}