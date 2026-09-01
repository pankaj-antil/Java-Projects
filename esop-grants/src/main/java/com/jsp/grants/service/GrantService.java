package com.jsp.grants.service;

import com.jsp.grants.dto.AppResponseDto;
import com.jsp.grants.dto.GrantDto;

import java.util.List;

public interface GrantService {

    public AppResponseDto processUploadGrants(List<GrantDto> grantList) ;

    public void processFetchGrants(List<GrantDto> grantList) ;

}
