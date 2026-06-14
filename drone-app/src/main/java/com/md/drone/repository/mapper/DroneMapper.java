package com.md.drone.repository.mapper;

import com.md.drone.domain.Drone;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 表 {@code t_drone} 的 MyBatis 映射器。
 */
@Mapper
public interface DroneMapper {

    /**
     * 新增一行并回填主键。
     *
     * @param row 行数据
     * @return 影响行数
     */
    int insert(Drone row);

    /**
     * 按主键更新可写字段与更新时间。
     *
     * @param row 行数据（须含主键）
     * @return 影响行数
     */
    int updateById(Drone row);

    /**
     * 按主键删除。
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(@Param("id") long id);

    /**
     * 按主键查询。
     *
     * @param id 主键
     * @return 行或 null
     */
    Drone selectById(@Param("id") long id);

    /**
     * 列表查询，名称模糊；{@code nameLike} 为 null 时不过滤。
     *
     * @param nameLike 含百分号的 like 值，如 {@code %x%}
     * @return 列表
     */
    List<Drone> selectList(@Param("nameLike") String nameLike);
}
