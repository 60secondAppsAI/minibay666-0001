package com.minibay666.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibay666.domain.PromoCode;
import com.minibay666.dto.PromoCodeDTO;
import com.minibay666.dto.PromoCodeSearchDTO;
import com.minibay666.dto.PromoCodePageDTO;
import com.minibay666.dto.PromoCodeConvertCriteriaDTO;
import com.minibay666.service.GenericService;
import com.minibay666.dto.common.RequestDTO;
import com.minibay666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PromoCodeService extends GenericService<PromoCode, Integer> {

	List<PromoCode> findAll();

	ResultDTO addPromoCode(PromoCodeDTO promoCodeDTO, RequestDTO requestDTO);

	ResultDTO updatePromoCode(PromoCodeDTO promoCodeDTO, RequestDTO requestDTO);

    Page<PromoCode> getAllPromoCodes(Pageable pageable);

    Page<PromoCode> getAllPromoCodes(Specification<PromoCode> spec, Pageable pageable);

	ResponseEntity<PromoCodePageDTO> getPromoCodes(PromoCodeSearchDTO promoCodeSearchDTO);
	
	List<PromoCodeDTO> convertPromoCodesToPromoCodeDTOs(List<PromoCode> promoCodes, PromoCodeConvertCriteriaDTO convertCriteria);

	PromoCodeDTO getPromoCodeDTOById(Integer promoCodeId);



	
}
