package com.example.tms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import com.example.tms.entity.UserAuthenticate;

@Repository
public interface UserAuthenticateRepository extends JpaRepository<UserAuthenticate,Long>{
    
    Optional<UserAuthenticate> findByUserofficialmail(String userofficialmail);

}
