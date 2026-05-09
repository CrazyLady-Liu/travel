package com.pets.mapper;

import com.pets.entity.PetOrder;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PetOrderMapper {

    @Select("SELECT o.*, pu.nickname as publisherNickname, pu.avatar as publisherAvatar, " +
            "tu.nickname as takerNickname, tu.avatar as takerAvatar, " +
            "pi.pet_name as petName, pi.pet_type as petType, pi.breed as petBreed, pi.avatar as petAvatar " +
            "FROM pet_orders o " +
            "LEFT JOIN pet_users pu ON o.publisher_id = pu.id " +
            "LEFT JOIN pet_users tu ON o.taker_id = tu.id " +
            "LEFT JOIN pet_info pi ON o.pet_id = pi.id " +
            "WHERE o.order_status = 'PENDING' " +
            "ORDER BY o.created_at DESC")
    List<PetOrder> findAllPending();

    @Select("SELECT o.*, pu.nickname as publisherNickname, pu.avatar as publisherAvatar, " +
            "tu.nickname as takerNickname, tu.avatar as takerAvatar, " +
            "pi.pet_name as petName, pi.pet_type as petType, pi.breed as petBreed, pi.avatar as petAvatar " +
            "FROM pet_orders o " +
            "LEFT JOIN pet_users pu ON o.publisher_id = pu.id " +
            "LEFT JOIN pet_users tu ON o.taker_id = tu.id " +
            "LEFT JOIN pet_info pi ON o.pet_id = pi.id " +
            "WHERE o.publisher_id = #{publisherId} " +
            "ORDER BY o.created_at DESC")
    List<PetOrder> findByPublisherId(Long publisherId);

    @Select("SELECT o.*, pu.nickname as publisherNickname, pu.avatar as publisherAvatar, " +
            "tu.nickname as takerNickname, tu.avatar as takerAvatar, " +
            "pi.pet_name as petName, pi.pet_type as petType, pi.breed as petBreed, pi.avatar as petAvatar " +
            "FROM pet_orders o " +
            "LEFT JOIN pet_users pu ON o.publisher_id = pu.id " +
            "LEFT JOIN pet_users tu ON o.taker_id = tu.id " +
            "LEFT JOIN pet_info pi ON o.pet_id = pi.id " +
            "WHERE o.taker_id = #{takerId} " +
            "ORDER BY o.created_at DESC")
    List<PetOrder> findByTakerId(Long takerId);

    @Select("SELECT o.*, pu.nickname as publisherNickname, pu.avatar as publisherAvatar, " +
            "tu.nickname as takerNickname, tu.avatar as takerAvatar, " +
            "pi.pet_name as petName, pi.pet_type as petType, pi.breed as petBreed, pi.avatar as petAvatar " +
            "FROM pet_orders o " +
            "LEFT JOIN pet_users pu ON o.publisher_id = pu.id " +
            "LEFT JOIN pet_users tu ON o.taker_id = tu.id " +
            "LEFT JOIN pet_info pi ON o.pet_id = pi.id " +
            "WHERE o.id = #{id}")
    PetOrder findById(Long id);

    @Insert("INSERT INTO pet_orders (publisher_id, pet_id, order_title, description, service_address, service_date, start_time, duration, reward, publish_remark) " +
            "VALUES (#{publisherId}, #{petId}, #{orderTitle}, #{description}, #{serviceAddress}, #{serviceDate}, #{startTime}, #{duration}, #{reward}, #{publishRemark})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(PetOrder order);

    @Update("UPDATE pet_orders SET taker_id = #{takerId}, order_status = 'IN_PROGRESS', updated_at = CURRENT_TIMESTAMP WHERE id = #{id} AND order_status = 'PENDING'")
    int takeOrder(@Param("id") Long id, @Param("takerId") Long takerId);

    @Update("UPDATE pet_orders SET order_status = 'COMPLETED', updated_at = CURRENT_TIMESTAMP WHERE id = #{id}")
    int completeOrder(Long id);

    @Update("UPDATE pet_orders SET order_status = 'CANCELLED', updated_at = CURRENT_TIMESTAMP WHERE id = #{id}")
    int cancelOrder(Long id);
}
