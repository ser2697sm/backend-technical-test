package com.sergiomartinez.backendtechnicaltest.users.repository;

import com.sergiomartinez.backendtechnicaltest.users.entity.UsersEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;


public interface UserRepository extends JpaRepository<UsersEntity, UUID> {

        @Query("""
       SELECT u FROM UsersEntity u
       WHERE (LOWER(u.name) LIKE LOWER(CONCAT('%', :search, '%'))
           OR LOWER(u.surnames) LIKE LOWER(CONCAT('%', :search, '%')))
         AND u.active = :active
       """)
      List<UsersEntity> search(@Param("search")String search,@Param("active")boolean active);

}
