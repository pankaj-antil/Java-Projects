package com.jsp.grants.controller;

import com.jsp.grants.dto.AppResponseDto;
import com.jsp.grants.dto.GrantDto;
import com.jsp.grants.service.GrantService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;



@RestController
@AllArgsConstructor
public class GrantController {

    GrantService grantService;

    @RequestMapping(value="/uploadGrants")
    public @ResponseBody AppResponseDto uploadGrants(@RequestBody List<GrantDto> grantList){
        return grantService.processUploadGrants(grantList);
    }

    public void fetchGrants(){

    }
}


//Assignment : one endpoint to return response  GET & return AppReponseDto in Controller
