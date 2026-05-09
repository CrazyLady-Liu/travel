package com.example.reimbursement.mapper;

import com.example.reimbursement.entity.ToyOrder;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ToyOrderMapper {
    @Insert("INSERT INTO toy_order (user_id, order_no, toy_name, toy_type, toy_condition, toy_age, quantity, description, estimated_price, status, pickup_address, pickup_time, contact_name, contact_phone) " +
            "VALUES (#{userId}, #{orderNo}, #{toyName}, #{toyType}, #{toyCondition}, #{toyAge}, #{quantity}, #{description}, #{estimatedPrice}, #{status}, #{pickupAddress}, #{pickupTime}, #{contactName}, #{contactPhone})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(ToyOrder order);

    @Select("SELECT * FROM toy_order WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<ToyOrder> selectByUserId(Long userId);

    @Select("SELECT * FROM toy_order ORDER BY create_time DESC")
    List<ToyOrder> selectAll();

    @Select("SELECT * FROM toy_order WHERE id = #{id}")
    ToyOrder selectById(Long id);

    @Update("UPDATE toy_order SET status = #{status}, final_price = #{finalPrice}, update_time = CURRENT_TIMESTAMP WHERE id = #{id}")
    int updateStatusAndPrice(@Param("id") Long id, @Param("status") String status, @Param("finalPrice") java.math.BigDecimal finalPrice);

    @Update("UPDATE toy_order SET status = #{status}, pickup_address = #{pickupAddress}, pickup_time = #{pickupTime}, update_time = CURRENT_TIMESTAMP WHERE id = #{id}")
    int updatePickup(@Param("id") Long id, @Param("status") String status, @Param("pickupAddress") String pickupAddress, @Param("pickupTime") java.time.LocalDateTime pickupTime);

    @Update("UPDATE toy_order SET status = #{status}, update_time = CURRENT_TIMESTAMP WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") String status);
}
