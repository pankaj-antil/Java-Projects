package com.jsp.grants.service.impl;

import com.jsp.grants.dto.GrantDto;
import com.jsp.grants.model.GrantModel;
import com.jsp.grants.repository.GrantRepository;
import com.jsp.grants.service.GrantService;
import com.jsp.grants.util.SequenceGeneratorUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GrantServiceImpl implements GrantService {

    private final GrantRepository grantRepository;

    public GrantServiceImpl(GrantRepository grantRepository) {
        this.grantRepository = grantRepository;
    }

    @Override
    public void processUploadGrants(List<GrantDto> grantList) {

        for (GrantDto dto : grantList) {

            GrantModel grant = new GrantModel();

            grant.setEmpId(SequenceGeneratorUtil.generateAltKey().toString());
            grant.setEmpBand(dto.getEmpBand());
            grant.setGrantNumbers(dto.getGrantNumbers());
            grant.setGrantPrice(dto.getGrantPrice());
            grant.setFrequency(dto.getFrequency());

            // System-generated/default values
            grant.setGrantStatus("PENDING");
            grant.setIsAccepted("PENDING");
            grant.setAcceptedDate(null);

           // grantRepository.save(grant);
        }
    }
}
