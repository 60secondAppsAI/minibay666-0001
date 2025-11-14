package com.minibay666.dao;

import java.util.List;
import java.util.Date;

import com.minibay666.dao.GenericDAO;
import com.minibay666.domain.Refund;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface RefundDAO extends GenericDAO<Refund, Integer> {
  
	List<Refund> findAll();
	


}

