package com.minibay666.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibay666.domain.ShippingDetails;
import com.minibay666.dto.ShippingDetailsDTO;
import com.minibay666.dto.ShippingDetailsSearchDTO;
import com.minibay666.dto.ShippingDetailsPageDTO;
import com.minibay666.dto.ShippingDetailsConvertCriteriaDTO;
import com.minibay666.service.GenericService;
import com.minibay666.dto.common.RequestDTO;
import com.minibay666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ShippingDetailsService extends GenericService<ShippingDetails, Integer> {

	List<ShippingDetails> findAll();

	ResultDTO addShippingDetails(ShippingDetailsDTO shippingDetailsDTO, RequestDTO requestDTO);

	ResultDTO updateShippingDetails(ShippingDetailsDTO shippingDetailsDTO, RequestDTO requestDTO);

    Page<ShippingDetails> getAllShippingDetailss(Pageable pageable);

    Page<ShippingDetails> getAllShippingDetailss(Specification<ShippingDetails> spec, Pageable pageable);

	ResponseEntity<ShippingDetailsPageDTO> getShippingDetailss(ShippingDetailsSearchDTO shippingDetailsSearchDTO);
	
	List<ShippingDetailsDTO> convertShippingDetailssToShippingDetailsDTOs(List<ShippingDetails> shippingDetailss, ShippingDetailsConvertCriteriaDTO convertCriteria);

	ShippingDetailsDTO getShippingDetailsDTOById(Integer shippingDetailsId);



	
}
