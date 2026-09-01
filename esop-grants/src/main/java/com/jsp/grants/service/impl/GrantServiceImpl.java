package com.jsp.grants.service.impl;

import com.jsp.grants.dto.AppResponseDto;
import com.jsp.grants.dto.GrantDto;
import com.jsp.grants.model.GrantModel;
import com.jsp.grants.repository.GrantRepository;
import com.jsp.grants.service.GrantService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GrantServiceImpl implements GrantService {

    private final GrantRepository grantRepository;

    public GrantServiceImpl(GrantRepository grantRepository) {
        this.grantRepository = grantRepository;
    }

    @Override
    public AppResponseDto processUploadGrants(List<GrantDto> grantList) {

        AppResponseDto responseDto = null;
        try{

            List<GrantModel> grantModelList = grantList.stream().map(grantDto -> {
                GrantModel grantModel = new GrantModel();
                grantModel.setGrantNumbers(grantDto.getGrantNumbers());
                grantModel.setGrantPrice(grantDto.getGrantPrice());
                grantModel.setCreatedBy("ADMIN");
                grantModel.setCreatedDate(new Date());

                return grantModel;
            }).collect(Collectors.toList());

                List<GrantModel> savedGrantModelList = grantRepository.saveAll(grantModelList);

                responseDto = new AppResponseDto("SUCCESS","200",null,"Hello");


        }catch(Exception e){
            responseDto = new AppResponseDto("FAILURE","500",null,e.getMessage());

        }
        return responseDto;
    }



    @Override
    public void processFetchGrants(List<GrantDto> grantList) {

    }
}
