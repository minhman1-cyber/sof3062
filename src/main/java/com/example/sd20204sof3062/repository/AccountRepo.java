package com.example.sd20204sof3062.repository;

import com.example.sd20204sof3062.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepo extends JpaRepository<Account, Integer> {
    Optional<Account> findAccountByUsername(String usernam);
}
