package com.fintech.fintech.repositories;

import com.fintech.fintech.models.User;
import jakarta.persistence.LockModeType;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
    User getUserByPhone(String phone);

    UserDetails findUserByPhone(String phone) throws UsernameNotFoundException;

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Transactional
    @Modifying
    @Query(value = "update users set balance = :sendersBalance where phone = :phone",nativeQuery = true)
    void updateBalance(@Param("sendersBalance") double sendersBalance, @Param("phone") String phone);
}
