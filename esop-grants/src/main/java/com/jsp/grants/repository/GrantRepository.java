package com.jsp.grants.repository;

import com.jsp.grants.model.GrantModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;

@Repository
public interface GrantRepository extends JpaRepository<GrantModel, BigInteger> {


}
